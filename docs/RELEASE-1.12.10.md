# Debloater 1.12.10

Small safety release from a code review of the backup code; no GUI change.

- **Backups:** the APK backup now checks the copied size even when the app cannot read the original file itself (it asks the shell for the size), so a truncated copy made through Shizuku is no longer accepted as a good backup.
- **Restore:** APK file names listed in a backup are ignored if they contain a path separator, so a hand-edited backup cannot point outside its own folder.

Android 11+, versionCode 35, permanent signing identity unchanged. Not yet tested on a device.
