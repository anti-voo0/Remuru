package androidx.core.view.accessibility;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.c1;

/* JADX INFO: compiled from: AccessibilityClickableSpanCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final String f43701d = "ACCESSIBILITY_CLICKABLE_SPAN_ID";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f43703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43704c;

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public a(int i10, b0 b0Var, int i11) {
        this.f43702a = i10;
        this.f43703b = b0Var;
        this.f43704c = i11;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f43702a);
        this.f43703b.T0(this.f43704c, bundle);
    }
}