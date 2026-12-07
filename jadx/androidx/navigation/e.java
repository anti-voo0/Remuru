package androidx.navigation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityNavArgsLazy.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/navigation/h0;", "Args", "Landroid/app/Activity;", "Landroidx/navigation/i0;", "a", "(Landroid/app/Activity;)Landroidx/navigation/i0;", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/ActivityNavArgsLazyKt")
final /* synthetic */ class e {

    /* JADX INFO: compiled from: ActivityNavArgsLazy.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function0<Bundle> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f58965a;

        public a(Activity activity) {
            this.f58965a = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Intent intent = this.f58965a.getIntent();
            if (intent == null) {
                throw new IllegalStateException("Activity " + this.f58965a + " has a null Intent");
            }
            Activity activity = this.f58965a;
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras;
            }
            throw new IllegalStateException("Activity " + activity + " has null extras in " + intent);
        }
    }

    @androidx.annotation.l0
    public static final <Args extends h0> i0<Args> a(Activity activity) {
        Intrinsics.p(activity, "<this>");
        Intrinsics.P();
        throw null;
    }
}