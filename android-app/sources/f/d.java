package f;

/* JADX INFO: loaded from: classes.dex */
public enum d {
    f853b("Checks passed."),
    f854c("The game is not installed on this device."),
    f855d("The installed game has no arm64-v8a native library. This loader supports 64-bit ARM only."),
    f856e("The installed game's ABI does not match this device or this loader build."),
    f857f("The game is installed but its files could not be read."),
    f858g("The game's version could not be determined."),
    f859h("The package under the game's identifier is too small to be the game. It looks like a test stub."),
    f860i("The game's Unity version could not be determined from its own artefacts."),
    f861j("The loader payload is not installed."),
    f862k("A payload file does not match its recorded hash. Refusing to load it."),
    l("The payload manifest lists files that are not present."),
    f863m("The loader workspace could not be created or written."),
    f864n("This device is not arm64-v8a.");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f866a;

    d(String str) {
        this.f866a = str;
    }
}
