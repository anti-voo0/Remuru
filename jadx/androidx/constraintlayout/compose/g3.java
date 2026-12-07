package androidx.constraintlayout.compose;

import android.annotation.SuppressLint;
import androidx.constraintlayout.core.parser.CLParsingException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "content", "Landroidx/constraintlayout/compose/d3;", "a", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/d3;", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/constraintlayout/compose/TransitionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class g3 {
    @s0
    @qd.l
    @SuppressLint({"ComposableNaming"})
    public static final d3 a(@qd.l @org.intellij.lang.annotations.d("json5") String str) {
        androidx.constraintlayout.core.parser.h hVarD;
        try {
            hVarD = androidx.constraintlayout.core.parser.i.d(str);
        } catch (CLParsingException e10) {
            e10.toString();
            hVarD = null;
        }
        if (hVarD != null) {
            return new f3(hVarD);
        }
        f3.f37989b.getClass();
        return f3.c();
    }
}