package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/font/d;", "Landroidx/compose/ui/text/font/x;", "Landroidx/compose/ui/text/font/o0;", "loadingStrategy", "Landroidx/compose/ui/text/font/d$a;", "typefaceLoader", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "<init>", "(ILandroidx/compose/ui/text/font/d$a;Landroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ILandroidx/compose/ui/text/font/d$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "I", "()I", "d", "Landroidx/compose/ui/text/font/d$a;", "a", "()Landroidx/compose/ui/text/font/d$a;", "e", "Landroidx/compose/ui/text/font/u0$e;", "()Landroidx/compose/ui/text/font/u0$e;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class d implements x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36383f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a f36385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u0.e f36386e;

    /* JADX INFO: compiled from: AndroidFont.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/d$a;", "", "Landroid/content/Context;", "context", "Landroidx/compose/ui/text/font/d;", "font", "Landroid/graphics/Typeface;", "a", "(Landroid/content/Context;Landroidx/compose/ui/text/font/d;)Landroid/graphics/Typeface;", "b", "(Landroid/content/Context;Landroidx/compose/ui/text/font/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @qd.m
        Typeface a(@qd.l Context context, @qd.l d dVar);

        @qd.m
        Object b(@qd.l Context context, @qd.l d dVar, @qd.l Continuation<? super Typeface> continuation);
    }

    public /* synthetic */ d(int i10, a aVar, u0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, aVar, eVar);
    }

    @qd.l
    public final a a() {
        return this.f36385d;
    }

    @Override // androidx.compose.ui.text.font.x
    public final int c() {
        return this.f36384c;
    }

    @qd.l
    public final u0.e e() {
        return this.f36386e;
    }

    @Deprecated(message = "Replaced with fontVariation constructor", replaceWith = @ReplaceWith(expression = "AndroidFont(loadingStrategy, typefaceLoader, FontVariation.Settings())", imports = {}))
    public /* synthetic */ d(int i10, a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, aVar);
    }

    private d(int i10, a aVar, u0.e eVar) {
        this.f36384c = i10;
        this.f36385d = aVar;
        this.f36386e = eVar;
    }

    private d(int i10, a aVar) {
        this(i10, aVar, new u0.e(new u0.a[0]));
    }
}