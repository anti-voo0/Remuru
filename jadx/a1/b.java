package a1;

import android.os.LocaleList;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.platform.c0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AndroidLocaleDelegate.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"La1/b;", "La1/g;", "<init>", "()V", "Landroid/os/LocaleList;", "a", "Landroid/os/LocaleList;", "lastPlatformLocaleList", "La1/e;", "b", "La1/e;", "lastLocaleList", "Landroidx/compose/ui/text/platform/c0;", "c", "Landroidx/compose/ui/text/platform/c0;", "lock", "()La1/e;", "current", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@x0(api = 24)
@SourceDebugExtension({"SMAP\nAndroidLocaleDelegate.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidLocaleDelegate.android.kt\nandroidx/compose/ui/text/intl/AndroidLocaleDelegateAPI24\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n28#2:59\n1#3:60\n*S KotlinDebug\n*F\n+ 1 AndroidLocaleDelegate.android.kt\nandroidx/compose/ui/text/intl/AndroidLocaleDelegateAPI24\n*L\n36#1:59\n*E\n"})
public final class b implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private LocaleList f33a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private e f34b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final c0 f35c = new c0();

    @Override // a1.g
    @l
    public e a() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.f35c) {
            e eVar = this.f34b;
            if (eVar != null && localeList == this.f33a) {
                return eVar;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new d(localeList.get(i10)));
            }
            e eVar2 = new e(arrayList);
            this.f33a = localeList;
            this.f34b = eVar2;
            return eVar2;
        }
    }
}