# Device configuration for Nothing Phone (4a)

The Nothing Phone (4a) (codenamed _"Frogger"_) is midrange smartphone from Nothing.

It was released in March 2026.

## Device specifications

Basic   | Spec Sheet
-------:|:-------------------------
CPU     | Octa-core (1×2.7 GHz Cortex-A720 + 3×2.4 GHz Cortex-A720 + 4×1.8 GHz Cortex-A520)
Chipset | Qualcomm Snapdragon 7s Gen 4 (SM7635) (4 nm)
GPU     | Adreno 810
Memory  | 6/8/12 GB, LPDDR4x
Storage | 128/256 GB, UFS 3.1
Shipped Android Version | 16
Battery | Li-ion 5400 mAh(India) and 5000 mAh(Global), non-removable
Display | 1224 × 2720 pixels, 6.78 inches (~440 ppi)
Camera  | 50 MP wide, 50 MP periscope telephoto (3.5× optical zoom), 8 MP ultrawide, 32 MP front
NFC     | India(No) Global(Yes)

### Note
Only available for the Nothing Phone (4a)

## Building crDroid 13.2

Product: `lineage_frogger` (crDroid 13.2 / Android 17, branch `17.0`).

```bash
repo init -u https://github.com/crdroidandroid/android.git -b 17.0 --git-lfs
mkdir -p .repo/local_manifests
curl -o .repo/local_manifests/frogger.xml https://raw.githubusercontent.com/FroggerLabs/crdroid/17.0/frogger.xml
repo sync -c -j8 --force-sync --no-clone-bundle --no-tags

export USE_CCACHE=1 CCACHE_EXEC=/usr/bin/ccache
ccache -M 50G
source build/envsetup.sh
brunch frogger
```

Run the build in `bash` (not `fish`). A full build needs about 32 GB RAM plus swap, because Soong analysis alone can use over 25 GB.

Dependencies are listed in `crdroid.dependencies`. Includes the stock Nothing Camera (`NTCamera`) and its camera HAL from `vendor/nothing/frogger`. Aperture is the default camera, and NTCamera is included next to it.

## Device picture

![Nothing Phone (4a)](https://www.notebookcheck.net/fileadmin/Notebooks/Nothing/Phone_4a/aPic_Nothing_Phone_4a-2208.jpg)
