package androidx.media3.ui;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.media3.common.m1;
import androidx.media3.ui.i0;

/* JADX INFO: compiled from: DefaultMediaDescriptionAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class d implements i0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final PendingIntent f58096a;

    public d(@androidx.annotation.q0 PendingIntent pendingIntent) {
        this.f58096a = pendingIntent;
    }

    @Override // androidx.media3.ui.i0.e
    @androidx.annotation.q0
    public Bitmap a(m1 m1Var, i0.b bVar) {
        byte[] bArr;
        if (m1Var.b0(18) && (bArr = m1Var.E2().f47942k) != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    @Override // androidx.media3.ui.i0.e
    @androidx.annotation.q0
    public CharSequence c(m1 m1Var) {
        if (!m1Var.b0(18)) {
            return null;
        }
        CharSequence charSequence = m1Var.E2().f47933b;
        return !TextUtils.isEmpty(charSequence) ? charSequence : m1Var.E2().f47935d;
    }

    @Override // androidx.media3.ui.i0.e
    public CharSequence d(m1 m1Var) {
        if (!m1Var.b0(18)) {
            return "";
        }
        CharSequence charSequence = m1Var.E2().f47936e;
        if (!TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence charSequence2 = m1Var.E2().f47932a;
        return charSequence2 != null ? charSequence2 : "";
    }

    @Override // androidx.media3.ui.i0.e
    @androidx.annotation.q0
    public PendingIntent e(m1 m1Var) {
        return this.f58096a;
    }
}