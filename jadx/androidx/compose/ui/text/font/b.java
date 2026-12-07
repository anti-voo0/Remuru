package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidPreloadedFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/font/b;", "Landroidx/compose/ui/text/font/k;", "Landroid/os/ParcelFileDescriptor;", "fileDescriptor", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "<init>", "(Landroid/os/ParcelFileDescriptor;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "f", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "", "toString", "()Ljava/lang/String;", "l", "Landroid/os/ParcelFileDescriptor;", "k", "()Landroid/os/ParcelFileDescriptor;", "m", "Ljava/lang/String;", "g", "cacheKey", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class b extends k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f36373n = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final ParcelFileDescriptor f36374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final String f36375m;

    public /* synthetic */ b(ParcelFileDescriptor parcelFileDescriptor, v0 v0Var, int i10, u0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcelFileDescriptor, v0Var, i10, eVar);
    }

    @Override // androidx.compose.ui.text.font.k
    @qd.m
    public Typeface f(@qd.m Context context) {
        return p1.f36502a.c(this.f36374l, context, e());
    }

    @Override // androidx.compose.ui.text.font.k
    @qd.m
    public String g() {
        return this.f36375m;
    }

    @qd.l
    public final ParcelFileDescriptor k() {
        return this.f36374l;
    }

    @qd.l
    public String toString() {
        return "Font(fileDescriptor=" + this.f36374l + ", weight=" + b() + ", style=" + ((Object) q0.i(d())) + ')';
    }

    private b(ParcelFileDescriptor parcelFileDescriptor, v0 v0Var, int i10, u0.e eVar) {
        super(v0Var, i10, eVar, null);
        this.f36374l = parcelFileDescriptor;
        j(f(null));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(ParcelFileDescriptor parcelFileDescriptor, v0 v0Var, int i10, u0.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        this(parcelFileDescriptor, v0Var, i10, eVar);
    }
}