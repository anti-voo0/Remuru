package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LayoutIntrinsics.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u0012R\u0014\u0010%\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010$R\u0013\u0010'\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010&R\u0011\u0010(\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\"\u0010\fR\u0011\u0010)\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\f¨\u0006*"}, d2 = {"Landroidx/compose/ui/text/android/l0;", "", "", "charSequence", "Landroid/text/TextPaint;", "textPaint", "", "textDirectionHeuristic", "<init>", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V", "", "b", "()F", "a", "start", "end", "e", "(II)F", "Ljava/lang/CharSequence;", "Landroid/text/TextPaint;", "c", "I", "d", "F", "_maxIntrinsicWidth", "_minIntrinsicWidth", "Landroid/text/BoringLayout$Metrics;", "f", "Landroid/text/BoringLayout$Metrics;", "_boringMetrics", "", "g", "Z", "boringMetricsIsInit", "h", "_charSequenceForIntrinsicWidth", "()Ljava/lang/CharSequence;", "charSequenceForIntrinsicWidth", "()Landroid/text/BoringLayout$Metrics;", "boringMetrics", "minIntrinsicWidth", "maxIntrinsicWidth", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutIntrinsics.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutIntrinsics.android.kt\nandroidx/compose/ui/text/android/LayoutIntrinsics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
public final class l0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36231i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f36232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final TextPaint f36233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f36235d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f36236e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private BoringLayout.Metrics f36237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private CharSequence f36239h;

    public l0(@qd.l CharSequence charSequence, @qd.l TextPaint textPaint, int i10) {
        this.f36232a = charSequence;
        this.f36233b = textPaint;
        this.f36234c = i10;
    }

    private final float a() {
        BoringLayout.Metrics metricsC = c();
        float fCeil = metricsC != null ? metricsC.width : -1;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(f(this, 0, 0, 3, null));
        }
        return n0.h(fCeil, this.f36232a, this.f36233b) ? fCeil + 0.5f : fCeil;
    }

    private final float b() {
        BreakIterator lineInstance = BreakIterator.getLineInstance(this.f36233b.getTextLocale());
        CharSequence charSequence = this.f36232a;
        int i10 = 0;
        lineInstance.setText(new d0(charSequence, 0, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, n0.f36249b);
        int next = lineInstance.next();
        while (true) {
            int i11 = i10;
            i10 = next;
            if (i10 == -1) {
                break;
            }
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new IntRange(i11, i10, 1));
            } else {
                IntRange intRange = (IntRange) priorityQueue.peek();
                if (intRange != null && intRange.l() - intRange.j() < i10 - i11) {
                    priorityQueue.poll();
                    priorityQueue.add(new IntRange(i11, i10, 1));
                }
            }
            next = lineInstance.next();
        }
        if (priorityQueue.isEmpty()) {
            return 0.0f;
        }
        Iterator it = priorityQueue.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntRange intRange2 = (IntRange) it.next();
        float fE = e(intRange2.j(), intRange2.l());
        while (it.hasNext()) {
            IntRange intRange3 = (IntRange) it.next();
            fE = Math.max(fE, e(intRange3.j(), intRange3.l()));
        }
        return fE;
    }

    private final CharSequence d() {
        CharSequence charSequence = this.f36239h;
        if (charSequence != null) {
            Intrinsics.m(charSequence);
            return charSequence;
        }
        if (!n0.f36248a) {
            return this.f36232a;
        }
        CharSequence charSequenceI = n0.i(this.f36232a);
        this.f36239h = charSequenceI;
        return charSequenceI;
    }

    private final float e(int i10, int i11) {
        return Layout.getDesiredWidth(d(), i10, i11, this.f36233b);
    }

    static /* synthetic */ float f(l0 l0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = l0Var.d().length();
        }
        return l0Var.e(i10, i11);
    }

    @qd.m
    public final BoringLayout.Metrics c() {
        if (!this.f36238g) {
            this.f36237f = k.f36206a.d(this.f36232a, this.f36233b, p1.l(this.f36234c));
            this.f36238g = true;
        }
        return this.f36237f;
    }

    public final float g() {
        if (!Float.isNaN(this.f36235d)) {
            return this.f36235d;
        }
        float fA = a();
        this.f36235d = fA;
        return fA;
    }

    public final float h() {
        if (!Float.isNaN(this.f36236e)) {
            return this.f36236e;
        }
        float fB = b();
        this.f36236e = fB;
        return fB;
    }
}