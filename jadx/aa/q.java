package aa;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnapshotDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Laa/q;", "", "", "code", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "ScreenLocked", "MissingAccessibility", "AccessibilityError", "MissingBackgroundPopup", "MissingScreenshotPermission", "ScreenshotPermissionOccupied", "MissingCameraPermission", "CameraOccupied", "UploadFailed", "Other", "MissingOverlayPermission", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    private final int code;
    public static final q ScreenLocked = new q("ScreenLocked", 0, 1);
    public static final q MissingAccessibility = new q("MissingAccessibility", 1, 2);
    public static final q AccessibilityError = new q("AccessibilityError", 2, 3);
    public static final q MissingBackgroundPopup = new q("MissingBackgroundPopup", 3, 4);
    public static final q MissingScreenshotPermission = new q("MissingScreenshotPermission", 4, 5);
    public static final q ScreenshotPermissionOccupied = new q("ScreenshotPermissionOccupied", 5, 6);
    public static final q MissingCameraPermission = new q("MissingCameraPermission", 6, 7);
    public static final q CameraOccupied = new q("CameraOccupied", 7, 8);
    public static final q UploadFailed = new q("UploadFailed", 8, 9);
    public static final q Other = new q("Other", 9, 10);
    public static final q MissingOverlayPermission = new q("MissingOverlayPermission", 10, 11);

    static {
        q[] qVarArrA = a();
        $VALUES = qVarArrA;
        $ENTRIES = EnumEntriesKt.c(qVarArrA);
    }

    private q(String str, int i10, int i11) {
        this.code = i11;
    }

    private static final /* synthetic */ q[] a() {
        return new q[]{ScreenLocked, MissingAccessibility, AccessibilityError, MissingBackgroundPopup, MissingScreenshotPermission, ScreenshotPermissionOccupied, MissingCameraPermission, CameraOccupied, UploadFailed, Other, MissingOverlayPermission};
    }

    @qd.l
    public static EnumEntries<q> c() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }

    public final int b() {
        return this.code;
    }
}