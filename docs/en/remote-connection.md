# Connecting Across Different Networks (Tailscale / Private Mesh VPN)

[English](remote-connection.md) · [한국어](../remote-connection.md) · [日本語](../ja/remote-connection.md)

While ENE Companion is designed around a **same private LAN (Wi-Fi)** setup, you can also connect from **different networks (such as mobile data LTE/5G or external Wi-Fi)** by installing a private mesh VPN such as **Tailscale** on both your PC and your Android device.

> [!NOTE]
> Exposing PC ports directly to the public internet via router port forwarding is not recommended. Using a private mesh VPN like Tailscale layers an encrypted private tunnel underneath ENE's own certificate-pinned TLS (`tls_v1`).

## How It Works

- ENE Companion validates TLS using your PC's pinned CA and the `ene-<server_id>.invalid` SNI rather than the literal IP address.
- Because of this, **switching the endpoint between a local LAN IP and a Tailscale IPv4 address keeps your existing pairing and certificate trust intact**—no app data reset or re-pairing is needed.
- **mDNS/NSD automatic discovery only works on the same local Wi-Fi/LAN.** Over Tailscale, VPN, or mobile data, connect by entering your PC's VPN IPv4 address manually via **Edit Address**.

## Prerequisites

1. Install [Tailscale](https://tailscale.com/) (or a similar private mesh VPN) on both your Windows PC and your Android device.
2. Sign in to the **same account / private network (Tailnet)** on both devices and make sure the VPN is active.
3. Note your PC's Tailscale **IPv4 address** (typically `100.x.y.z`) and your desktop ENE companion **port** (default `8765`).

> [!IMPORTANT]
> ENE Companion supports **IPv4 addresses** (or hostnames resolving to IPv4) only. IPv6 addresses (`fd7a:...`) are not supported—always enter the `100.x.y.z` IPv4 address.

## Setup Steps

### 1. Initial Pairing (Recommended: Same LAN or Both Devices on Tailscale)

- If you have already completed QR pairing on your home LAN, skip directly to Step 2.
- For first-time pairing with Tailscale active on both devices, desktop ENE includes active non-loopback IPv4 interfaces (up to 8 candidates)—which can include your Tailscale IPv4—in the pairing QR code.
- Open **QR Connect** in the Android app, scan the PC QR code, and approve the pairing explicitly on PC.

### 2. Connect via Manual Address from Another Network

1. Confirm Tailscale is connected on both your PC and Android phone.
2. Confirm the companion server is running in desktop ENE.
3. In ENE Companion, open **Edit Address** and enter:
   - **Host**: Your PC's Tailscale IPv4 address (for example, `100.x.y.z`)
   - **Port**: Your PC ENE companion port (default `8765`)
4. Once connected, chat sync, Live2D character display, audio, and camera sharing work just as they do on local LAN.

> [!TIP]
> When you return to your home Wi-Fi, you can either keep using the Tailscale IP or switch back to your local LAN IP (`192.168.x.x`, etc.) in **Edit Address** for direct local throughput. Neither switch requires re-pairing.

## Troubleshooting

| Symptom | What to Check |
| :--- | :--- |
| `pc_unreachable` | Verify Tailscale is active on both devices, the PC is awake, and the desktop ENE companion server is running. |
| Blocked by firewall | Check that Windows Firewall allows inbound traffic to the desktop ENE executable or companion port (default `8765`) on the Tailscale / private network profile. |
| `unsupported_address_family` | Make sure you entered an IPv4 address (`100.x.y.z`) rather than an IPv6 address (`fd7a:...`). |
| Automatic discovery cannot find PC | Expected behavior. mDNS/NSD discovery does not run across Tailscale/VPN/LTE/5G; enter the IPv4 address manually via **Edit Address**. |
| Drops after switching networks | Open **Connection Diagnostics** in the app to check the current stage and error code, then verify the saved IPv4/port and PC server status. |

## Notes

- Using mobile data or remote Wi-Fi may increase latency and data usage during initial Live2D model asset downloads, photo uploads, voice input, or camera sharing.
- Other private VPN tools that provide private IPv4 routing between both devices (such as WireGuard or ZeroTier) work the same way using manual IPv4 entry.
- VPN installation, account security, and firewall configuration are managed directly by the user.
