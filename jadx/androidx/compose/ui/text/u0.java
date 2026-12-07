package androidx.compose.ui.text;

import androidx.compose.runtime.a9;
import androidx.compose.ui.text.f;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ParagraphStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015Bs\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0016B7\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0017BO\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0018Bg\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ=\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b \u0010!Jm\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\"\u0010#Jy\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b$\u0010%Jo\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010\u001a\u001a\u0004\u0018\u00010(H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u00102\u001a\u0004\b3\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b7\u00108R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u00102\u001a\u0004\bD\u0010.R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bF\u0010.R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b&\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010N\u001a\u0004\u0018\u00010\u00028GX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010M\u001a\u0004\bJ\u0010KR\u001c\u0010R\u001a\u0004\u0018\u00010\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010M\u001a\u0004\bO\u0010PR\u001c\u0010V\u001a\u0004\u0018\u00010\u00108GX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010M\u001a\u0004\bS\u0010TR\u001c\u0010Z\u001a\u0004\u0018\u00010\u000e8GX\u0087\u0004¢\u0006\f\u0012\u0004\bY\u0010M\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Landroidx/compose/ui/text/u0;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/ui/text/style/l;", "textAlign", "Landroidx/compose/ui/text/style/o;", "textDirection", "Landroidx/compose/ui/unit/a0;", "lineHeight", "Landroidx/compose/ui/text/style/w;", "textIndent", "Landroidx/compose/ui/text/y0;", "platformStyle", "Landroidx/compose/ui/text/style/j;", "lineHeightStyle", "Landroidx/compose/ui/text/style/g;", "lineBreak", "Landroidx/compose/ui/text/style/e;", "hyphens", "Landroidx/compose/ui/text/style/y;", "textMotion", "<init>", "(IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "B", "(Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/u0;", "D", "a", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;)Landroidx/compose/ui/text/u0;", "g", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;)Landroidx/compose/ui/text/u0;", "e", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;)Landroidx/compose/ui/text/u0;", "c", "(Landroidx/compose/ui/text/style/l;Landroidx/compose/ui/text/style/o;JLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;Landroidx/compose/ui/text/style/g;Landroidx/compose/ui/text/style/e;Landroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/u0;", "i", "(IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;)Landroidx/compose/ui/text/u0;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "v", "b", "y", "J", "q", "()J", "d", "Landroidx/compose/ui/text/style/w;", "z", "()Landroidx/compose/ui/text/style/w;", "Landroidx/compose/ui/text/y0;", "s", "()Landroidx/compose/ui/text/y0;", "f", "Landroidx/compose/ui/text/style/j;", "r", "()Landroidx/compose/ui/text/style/j;", "p", "h", "m", "Landroidx/compose/ui/text/style/y;", "A", "()Landroidx/compose/ui/text/style/y;", "t", "()Landroidx/compose/ui/text/style/l;", "u", "()V", "deprecated_boxing_textAlign", "w", "()Landroidx/compose/ui/text/style/o;", "x", "deprecated_boxing_textDirection", "k", "()Landroidx/compose/ui/text/style/e;", "l", "deprecated_boxing_hyphens", "n", "()Landroidx/compose/ui/text/style/g;", "o", "deprecated_boxing_lineBreak", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyle\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,531:1\n81#2,4:532\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyle\n*L\n208#1:532,4\n*E\n"})
public final class u0 implements f.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f37112j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f37115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.w f37116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final y0 f37117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.j f37118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f37119g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f37120h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.style.y f37121i;

    public /* synthetic */ u0(int i10, int i11, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, j10, wVar, y0Var, jVar, i12, i13, yVar);
    }

    public static /* synthetic */ u0 C(u0 u0Var, u0 u0Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u0Var2 = null;
        }
        return u0Var.B(u0Var2);
    }

    public static /* synthetic */ u0 b(u0 u0Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = androidx.compose.ui.text.style.l.h(u0Var.f37113a);
        }
        if ((i10 & 2) != 0) {
            oVar = androidx.compose.ui.text.style.o.g(u0Var.f37114b);
        }
        if ((i10 & 4) != 0) {
            j10 = u0Var.f37115c;
        }
        if ((i10 & 8) != 0) {
            wVar = u0Var.f37116d;
        }
        androidx.compose.ui.text.style.w wVar2 = wVar;
        return u0Var.a(lVar, oVar, j10, wVar2);
    }

    public static /* synthetic */ u0 d(u0 u0Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, androidx.compose.ui.text.style.y yVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = androidx.compose.ui.text.style.l.h(u0Var.f37113a);
        }
        if ((i10 & 2) != 0) {
            oVar = androidx.compose.ui.text.style.o.g(u0Var.f37114b);
        }
        if ((i10 & 4) != 0) {
            j10 = u0Var.f37115c;
        }
        if ((i10 & 8) != 0) {
            wVar = u0Var.f37116d;
        }
        if ((i10 & 16) != 0) {
            y0Var = u0Var.f37117e;
        }
        if ((i10 & 32) != 0) {
            jVar = u0Var.f37118f;
        }
        if ((i10 & 64) != 0) {
            gVar = androidx.compose.ui.text.style.g.e(u0Var.f37119g);
        }
        if ((i10 & 128) != 0) {
            eVar = androidx.compose.ui.text.style.e.d(u0Var.f37120h);
        }
        if ((i10 & 256) != 0) {
            yVar = u0Var.f37121i;
        }
        androidx.compose.ui.text.style.e eVar2 = eVar;
        androidx.compose.ui.text.style.y yVar2 = yVar;
        long j11 = j10;
        return u0Var.c(lVar, oVar, j11, wVar, y0Var, jVar, gVar, eVar2, yVar2);
    }

    public static /* synthetic */ u0 f(u0 u0Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = androidx.compose.ui.text.style.l.h(u0Var.f37113a);
        }
        if ((i10 & 2) != 0) {
            oVar = androidx.compose.ui.text.style.o.g(u0Var.f37114b);
        }
        if ((i10 & 4) != 0) {
            j10 = u0Var.f37115c;
        }
        if ((i10 & 8) != 0) {
            wVar = u0Var.f37116d;
        }
        if ((i10 & 16) != 0) {
            y0Var = u0Var.f37117e;
        }
        if ((i10 & 32) != 0) {
            jVar = u0Var.f37118f;
        }
        if ((i10 & 64) != 0) {
            gVar = androidx.compose.ui.text.style.g.e(u0Var.f37119g);
        }
        if ((i10 & 128) != 0) {
            eVar = androidx.compose.ui.text.style.e.d(u0Var.f37120h);
        }
        androidx.compose.ui.text.style.e eVar2 = eVar;
        androidx.compose.ui.text.style.j jVar2 = jVar;
        androidx.compose.ui.text.style.w wVar2 = wVar;
        long j11 = j10;
        return u0Var.e(lVar, oVar, j11, wVar2, y0Var, jVar2, gVar, eVar2);
    }

    public static /* synthetic */ u0 h(u0 u0Var, androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = androidx.compose.ui.text.style.l.h(u0Var.f37113a);
        }
        if ((i10 & 2) != 0) {
            oVar = androidx.compose.ui.text.style.o.g(u0Var.f37114b);
        }
        if ((i10 & 4) != 0) {
            j10 = u0Var.f37115c;
        }
        if ((i10 & 8) != 0) {
            wVar = u0Var.f37116d;
        }
        if ((i10 & 16) != 0) {
            y0Var = u0Var.f37117e;
        }
        if ((i10 & 32) != 0) {
            jVar = u0Var.f37118f;
        }
        androidx.compose.ui.text.style.j jVar2 = jVar;
        androidx.compose.ui.text.style.w wVar2 = wVar;
        long j11 = j10;
        return u0Var.g(lVar, oVar, j11, wVar2, y0Var, jVar2);
    }

    public static u0 j(u0 u0Var, int i10, int i11, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = u0Var.f37113a;
        }
        if ((i14 & 2) != 0) {
            i11 = u0Var.f37114b;
        }
        if ((i14 & 4) != 0) {
            j10 = u0Var.f37115c;
        }
        if ((i14 & 8) != 0) {
            wVar = u0Var.f37116d;
        }
        if ((i14 & 16) != 0) {
            y0Var = u0Var.f37117e;
        }
        if ((i14 & 32) != 0) {
            jVar = u0Var.f37118f;
        }
        if ((i14 & 64) != 0) {
            i12 = u0Var.f37119g;
        }
        if ((i14 & 128) != 0) {
            i13 = u0Var.f37120h;
        }
        if ((i14 & 256) != 0) {
            yVar = u0Var.f37121i;
        }
        androidx.compose.ui.text.style.y yVar2 = yVar;
        u0Var.getClass();
        int i15 = i13;
        androidx.compose.ui.text.style.j jVar2 = jVar;
        androidx.compose.ui.text.style.w wVar2 = wVar;
        long j11 = j10;
        return new u0(i10, i11, j11, wVar2, y0Var, jVar2, i12, i15, yVar2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void l() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void o() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void u() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    public static /* synthetic */ void x() {
    }

    @qd.m
    public final androidx.compose.ui.text.style.y A() {
        return this.f37121i;
    }

    @a9
    @qd.l
    public final u0 B(@qd.m u0 u0Var) {
        return u0Var == null ? this : v0.a(this, u0Var.f37113a, u0Var.f37114b, u0Var.f37115c, u0Var.f37116d, u0Var.f37117e, u0Var.f37118f, u0Var.f37119g, u0Var.f37120h, u0Var.f37121i);
    }

    @a9
    @qd.l
    public final u0 D(@qd.l u0 u0Var) {
        return B(u0Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    public final u0 a(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar) {
        int iO;
        int iN;
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        int i10 = iO;
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        return new u0(i10, iN, j10, wVar, this.f37117e, this.f37118f, this.f37119g, this.f37120h, this.f37121i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public final u0 c(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, androidx.compose.ui.text.style.y yVar) {
        int iO;
        int iN;
        int iQ;
        int iK;
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        int i10 = iO;
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        int i11 = iN;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        int i12 = iQ;
        if (eVar != null) {
            iK = eVar.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        return new u0(i10, i11, j10, wVar, y0Var, jVar, i12, iK, yVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable copy constructor.")
    public final u0 e(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar) {
        int iO;
        int iN;
        int iQ;
        int iK;
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        int i10 = iO;
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        int i11 = iN;
        if (gVar != null) {
            iQ = gVar.q();
        } else {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        }
        int i12 = iQ;
        if (eVar != null) {
            iK = eVar.k();
        } else {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        }
        return new u0(i10, i11, j10, wVar, y0Var, jVar, i12, iK, this.f37121i);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f37113a == u0Var.f37113a && this.f37114b == u0Var.f37114b && androidx.compose.ui.unit.a0.j(this.f37115c, u0Var.f37115c) && Intrinsics.g(this.f37116d, u0Var.f37116d) && Intrinsics.g(this.f37117e, u0Var.f37117e) && Intrinsics.g(this.f37118f, u0Var.f37118f) && androidx.compose.ui.text.style.g.k(this.f37119g, u0Var.f37119g) && this.f37120h == u0Var.f37120h && Intrinsics.g(this.f37121i, u0Var.f37121i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    public final u0 g(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar) {
        int iO;
        int iN;
        if (lVar != null) {
            iO = lVar.o();
        } else {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        }
        int i10 = iO;
        if (oVar != null) {
            iN = oVar.n();
        } else {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        }
        return new u0(i10, iN, j10, wVar, y0Var, jVar, this.f37119g, this.f37120h, this.f37121i);
    }

    public int hashCode() {
        int iO = (androidx.compose.ui.unit.a0.o(this.f37115c) + androidx.compose.animation.core.r1.a(this.f37114b, Integer.hashCode(this.f37113a) * 31, 31)) * 31;
        androidx.compose.ui.text.style.w wVar = this.f37116d;
        int iHashCode = (iO + (wVar != null ? wVar.hashCode() : 0)) * 31;
        y0 y0Var = this.f37117e;
        int iHashCode2 = (iHashCode + (y0Var != null ? y0Var.hashCode() : 0)) * 31;
        androidx.compose.ui.text.style.j jVar = this.f37118f;
        int iA = androidx.compose.animation.core.r1.a(this.f37120h, (androidx.compose.ui.text.style.g.o(this.f37119g) + ((iHashCode2 + (jVar != null ? jVar.hashCode() : 0)) * 31)) * 31, 31);
        androidx.compose.ui.text.style.y yVar = this.f37121i;
        return iA + (yVar != null ? yVar.hashCode() : 0);
    }

    @qd.l
    public final u0 i(int i10, int i11, long j10, @qd.m androidx.compose.ui.text.style.w wVar, @qd.m y0 y0Var, @qd.m androidx.compose.ui.text.style.j jVar, int i12, int i13, @qd.m androidx.compose.ui.text.style.y yVar) {
        return new u0(i10, i11, j10, wVar, y0Var, jVar, i12, i13, yVar);
    }

    @qd.m
    @JvmName(name = "getHyphens-EaSxIns")
    public final androidx.compose.ui.text.style.e k() {
        return androidx.compose.ui.text.style.e.d(this.f37120h);
    }

    public final int m() {
        return this.f37120h;
    }

    @qd.m
    @JvmName(name = "getLineBreak-LgCVezo")
    public final androidx.compose.ui.text.style.g n() {
        return androidx.compose.ui.text.style.g.e(this.f37119g);
    }

    public final int p() {
        return this.f37119g;
    }

    public final long q() {
        return this.f37115c;
    }

    @qd.m
    public final androidx.compose.ui.text.style.j r() {
        return this.f37118f;
    }

    @qd.m
    public final y0 s() {
        return this.f37117e;
    }

    @qd.m
    @JvmName(name = "getTextAlign-buA522U")
    public final androidx.compose.ui.text.style.l t() {
        return androidx.compose.ui.text.style.l.h(this.f37113a);
    }

    @qd.l
    public String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) androidx.compose.ui.text.style.l.n(this.f37113a)) + ", textDirection=" + ((Object) androidx.compose.ui.text.style.o.m(this.f37114b)) + ", lineHeight=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37115c)) + ", textIndent=" + this.f37116d + ", platformStyle=" + this.f37117e + ", lineHeightStyle=" + this.f37118f + ", lineBreak=" + ((Object) androidx.compose.ui.text.style.g.p(this.f37119g)) + ", hyphens=" + ((Object) androidx.compose.ui.text.style.e.j(this.f37120h)) + ", textMotion=" + this.f37121i + ')';
    }

    public final int v() {
        return this.f37113a;
    }

    @qd.m
    @JvmName(name = "getTextDirection-mmuk1to")
    public final androidx.compose.ui.text.style.o w() {
        return androidx.compose.ui.text.style.o.g(this.f37114b);
    }

    public final int y() {
        return this.f37114b;
    }

    @qd.m
    public final androidx.compose.ui.text.style.w z() {
        return this.f37116d;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, androidx.compose.ui.text.style.y yVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, oVar, j10, wVar, y0Var, jVar, gVar, eVar, yVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineBreak, Hyphens, TextMotion are deprecated. Please use the new stable constructors.")
    public /* synthetic */ u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, oVar, j10, wVar, y0Var, jVar, gVar, eVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructors.")
    public /* synthetic */ u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, oVar, j10, wVar, y0Var, jVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "ParagraphStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, oVar, j10, wVar);
    }

    private u0(int i10, int i11, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar) {
        this.f37113a = i10;
        this.f37114b = i11;
        this.f37115c = j10;
        this.f37116d = wVar;
        this.f37117e = y0Var;
        this.f37118f = jVar;
        this.f37119g = i12;
        this.f37120h = i13;
        this.f37121i = yVar;
        androidx.compose.ui.unit.a0.f37194b.getClass();
        if (androidx.compose.ui.unit.a0.j(j10, androidx.compose.ui.unit.a0.f37196d)) {
            return;
        }
        if (androidx.compose.ui.unit.a0.n(j10) >= 0.0f) {
            return;
        }
        z0.a.g("lineHeight can't be negative (" + androidx.compose.ui.unit.a0.n(j10) + ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(int i10, int i11, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i12, int i13, androidx.compose.ui.text.style.y yVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        androidx.compose.ui.text.style.y yVar2;
        int i15;
        androidx.compose.ui.text.style.j jVar2;
        int i16;
        androidx.compose.ui.text.style.w wVar2;
        y0 y0Var2;
        if ((i14 & 1) != 0) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            i10 = androidx.compose.ui.text.style.l.f37054i;
        }
        if ((i14 & 2) != 0) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            i11 = androidx.compose.ui.text.style.o.f37068h;
        }
        if ((i14 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        wVar = (i14 & 8) != 0 ? null : wVar;
        y0Var = (i14 & 16) != 0 ? null : y0Var;
        jVar = (i14 & 32) != 0 ? null : jVar;
        if ((i14 & 64) != 0) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            i12 = androidx.compose.ui.text.style.g.f37002f;
        }
        if ((i14 & 128) != 0) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            i13 = androidx.compose.ui.text.style.e.f36996e;
        }
        if ((i14 & 256) != 0) {
            yVar2 = null;
            i16 = i12;
            i15 = i13;
            y0Var2 = y0Var;
            jVar2 = jVar;
            wVar2 = wVar;
        } else {
            yVar2 = yVar;
            i15 = i13;
            jVar2 = jVar;
            i16 = i12;
            wVar2 = wVar;
            y0Var2 = y0Var;
        }
        this(i10, i11, j10, wVar2, y0Var2, jVar2, i16, i15, yVar2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, androidx.compose.ui.text.style.y yVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        lVar = (i10 & 1) != 0 ? null : lVar;
        oVar = (i10 & 2) != 0 ? null : oVar;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        this(lVar, oVar, j10, (i10 & 8) != 0 ? null : wVar, (i10 & 16) != 0 ? null : y0Var, (i10 & 32) != 0 ? null : jVar, (i10 & 64) != 0 ? null : gVar, (i10 & 128) != 0 ? null : eVar, (i10 & 256) != 0 ? null : yVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, androidx.compose.ui.text.style.y yVar) {
        int iO;
        int iN;
        int iQ;
        int iK;
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        int i10 = iO;
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        int i11 = iN;
        if (gVar == null) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        } else {
            iQ = gVar.q();
        }
        int i12 = iQ;
        if (eVar == null) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        } else {
            iK = eVar.k();
        }
        this(i10, i11, j10, wVar, y0Var, jVar, i12, iK, yVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        lVar = (i10 & 1) != 0 ? null : lVar;
        oVar = (i10 & 2) != 0 ? null : oVar;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        this(lVar, oVar, j10, (i10 & 8) != 0 ? null : wVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar) {
        int iO;
        int iN;
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        int i10 = iO;
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        int i11 = iN;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        int i12 = androidx.compose.ui.text.style.g.f37002f;
        androidx.compose.ui.text.style.e.f36993b.getClass();
        this(i10, i11, j10, wVar, (y0) null, (androidx.compose.ui.text.style.j) null, i12, androidx.compose.ui.text.style.e.f36996e, (androidx.compose.ui.text.style.y) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        lVar = (i10 & 1) != 0 ? null : lVar;
        oVar = (i10 & 2) != 0 ? null : oVar;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        this(lVar, oVar, j10, (i10 & 8) != 0 ? null : wVar, (i10 & 16) != 0 ? null : y0Var, (i10 & 32) != 0 ? null : jVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar) {
        int iO;
        int iN;
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        int i10 = iO;
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        int i11 = iN;
        androidx.compose.ui.text.style.g.f36998b.getClass();
        int i12 = androidx.compose.ui.text.style.g.f37002f;
        androidx.compose.ui.text.style.e.f36993b.getClass();
        this(i10, i11, j10, wVar, y0Var, jVar, i12, androidx.compose.ui.text.style.e.f36996e, (androidx.compose.ui.text.style.y) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        lVar = (i10 & 1) != 0 ? null : lVar;
        oVar = (i10 & 2) != 0 ? null : oVar;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        this(lVar, oVar, j10, (i10 & 8) != 0 ? null : wVar, (i10 & 16) != 0 ? null : y0Var, (i10 & 32) != 0 ? null : jVar, (i10 & 64) != 0 ? null : gVar, (i10 & 128) != 0 ? null : eVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private u0(androidx.compose.ui.text.style.l lVar, androidx.compose.ui.text.style.o oVar, long j10, androidx.compose.ui.text.style.w wVar, y0 y0Var, androidx.compose.ui.text.style.j jVar, androidx.compose.ui.text.style.g gVar, androidx.compose.ui.text.style.e eVar) {
        int iO;
        int iN;
        int iQ;
        int iK;
        if (lVar == null) {
            androidx.compose.ui.text.style.l.f37047b.getClass();
            iO = androidx.compose.ui.text.style.l.f37054i;
        } else {
            iO = lVar.o();
        }
        int i10 = iO;
        if (oVar == null) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            iN = androidx.compose.ui.text.style.o.f37068h;
        } else {
            iN = oVar.n();
        }
        int i11 = iN;
        if (gVar == null) {
            androidx.compose.ui.text.style.g.f36998b.getClass();
            iQ = androidx.compose.ui.text.style.g.f37002f;
        } else {
            iQ = gVar.q();
        }
        int i12 = iQ;
        if (eVar == null) {
            androidx.compose.ui.text.style.e.f36993b.getClass();
            iK = androidx.compose.ui.text.style.e.f36996e;
        } else {
            iK = eVar.k();
        }
        this(i10, i11, j10, wVar, y0Var, jVar, i12, iK, (androidx.compose.ui.text.style.y) null);
    }
}