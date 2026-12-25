# ProjectT5Recomp

Experimental Android integration of Call of Duty: Black Ops (T5), based on [T5Jool](https://github.com/Joolace/T5-Jool---Black-Ops-Recomp).

## Status

Bootstrap only. No custom APK or playable build is provided yet.

## Upstream engine

- T5Jool / OpenBLOPS-NX, GPL-3.0
- Pinned reference: `alpha-v0.24` (`7b0d407`)
- Android: ARM64; generic ARMv8.0 build is the initial target.
- Requires user-owned PC game data. No game assets are included.

## Build baseline (Linux)

```bash
git clone --recursive --branch alpha-v0.24 https://github.com/Joolace/T5-Jool---Black-Ops-Recomp.git upstream/t5jool
cd upstream/t5jool
bash tools/android/setup.sh
T5_ARMV80=1 bash tools/t5/build_android.sh
```

See upstream README and build scripts for prerequisites and license terms. Preserve upstream notices and GPL-3.0 source obligations when distributing modifications.

## Planned integration

- Package name: `com.t5recomp` (not yet applied)
- Custom launcher and game-data import
- Device testing before claiming compatibility

Not affiliated with Activision, Treyarch or T5Jool.
