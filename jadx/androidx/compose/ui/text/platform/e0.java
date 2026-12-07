package androidx.compose.ui.text.platform;

import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import androidx.annotation.c1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.y4;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: URLSpanCache.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R&\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R&\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0004\u0012\u00020\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/platform/e0;", "", "<init>", "()V", "Landroidx/compose/ui/text/y4;", "urlAnnotation", "Landroid/text/style/URLSpan;", "c", "(Landroidx/compose/ui/text/y4;)Landroid/text/style/URLSpan;", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/c0$b;", "urlRange", "b", "(Landroidx/compose/ui/text/f$e;)Landroid/text/style/URLSpan;", "Landroidx/compose/ui/text/c0;", "linkRange", "Landroid/text/style/ClickableSpan;", "a", "(Landroidx/compose/ui/text/f$e;)Landroid/text/style/ClickableSpan;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "spansByAnnotation", "urlSpansByAnnotation", "Landroidx/compose/ui/text/platform/u;", "linkSpansWithListenerByAnnotation", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@c1({c1.a.LIBRARY_GROUP})
@androidx.compose.ui.text.z
@SourceDebugExtension({"SMAP\nURLSpanCache.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URLSpanCache.android.kt\nandroidx/compose/ui/text/platform/URLSpanCache\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,76:1\n384#2,7:77\n384#2,7:84\n384#2,7:91\n*S KotlinDebug\n*F\n+ 1 URLSpanCache.android.kt\nandroidx/compose/ui/text/platform/URLSpanCache\n*L\n56#1:77,7\n59#1:84,7\n66#1:91,7\n*E\n"})
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36922d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final WeakHashMap<y4, URLSpan> f36923a = new WeakHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final WeakHashMap<f.e<c0.b>, URLSpan> f36924b = new WeakHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final WeakHashMap<f.e<androidx.compose.ui.text.c0>, u> f36925c = new WeakHashMap<>();

    @qd.m
    public final ClickableSpan a(@qd.l f.e<androidx.compose.ui.text.c0> eVar) {
        WeakHashMap<f.e<androidx.compose.ui.text.c0>, u> weakHashMap = this.f36925c;
        u uVar = weakHashMap.get(eVar);
        if (uVar == null) {
            uVar = new u(eVar.h());
            weakHashMap.put(eVar, uVar);
        }
        return uVar;
    }

    @qd.l
    public final URLSpan b(@qd.l f.e<c0.b> eVar) {
        WeakHashMap<f.e<c0.b>, URLSpan> weakHashMap = this.f36924b;
        URLSpan uRLSpan = weakHashMap.get(eVar);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(eVar.h().e());
            weakHashMap.put(eVar, uRLSpan);
        }
        return uRLSpan;
    }

    @qd.l
    public final URLSpan c(@qd.l y4 y4Var) {
        WeakHashMap<y4, URLSpan> weakHashMap = this.f36923a;
        URLSpan uRLSpan = weakHashMap.get(y4Var);
        if (uRLSpan == null) {
            uRLSpan = new URLSpan(y4Var.a());
            weakHashMap.put(y4Var, uRLSpan);
        }
        return uRLSpan;
    }
}