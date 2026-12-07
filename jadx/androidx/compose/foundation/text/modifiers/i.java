package androidx.compose.foundation.text.modifiers;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/unit/a0;", "other", "b", "(JJ)J", "a", "J", "DefaultFontSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraphLayoutCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCacheKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,532:1\n252#2:533\n147#3,2:534\n147#3,2:536\n*S KotlinDebug\n*F\n+ 1 MultiParagraphLayoutCache.kt\nandroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCacheKt\n*L\n520#1:533\n523#1:534,2\n525#1:536,2\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f14883a = androidx.compose.ui.unit.b0.m(14);

    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j10, long j11) {
        if (!androidx.compose.ui.unit.a0.p(j11)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) androidx.compose.ui.unit.a0.u(j11)) + org.apache.commons.io.j.f116242a);
        }
        if (androidx.compose.ui.unit.a0.p(j10)) {
            throw new IllegalStateException("Cannot convert Em to Px when style.fontSize is Em (" + ((Object) androidx.compose.ui.unit.a0.u(j11)) + "). Please declare the style.fontSize with Sp units instead.");
        }
        long j12 = j10 & 1095216660480L;
        if (j12 != 0) {
            float fN = androidx.compose.ui.unit.a0.n(j11);
            androidx.compose.ui.unit.b0.b(j10);
            return androidx.compose.ui.unit.b0.v(j12, androidx.compose.ui.unit.a0.n(j10) * fN);
        }
        long j13 = f14883a;
        float fN2 = androidx.compose.ui.unit.a0.n(j11);
        androidx.compose.ui.unit.b0.b(j13);
        return androidx.compose.ui.unit.b0.v(1095216660480L & j13, androidx.compose.ui.unit.a0.n(j13) * fN2);
    }
}