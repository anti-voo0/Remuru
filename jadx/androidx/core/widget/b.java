package androidx.core.widget;

import android.os.Build;
import androidx.annotation.c1;

/* JADX INFO: compiled from: AutoSizeableTextView.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public interface b {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final boolean f44440a0;

    static {
        f44440a0 = Build.VERSION.SDK_INT >= 27;
    }

    int getAutoSizeMaxTextSize();

    int getAutoSizeMinTextSize();

    int getAutoSizeStepGranularity();

    int[] getAutoSizeTextAvailableSizes();

    int getAutoSizeTextType();

    void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException;

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException;

    void setAutoSizeTextTypeWithDefaults(int i10);
}