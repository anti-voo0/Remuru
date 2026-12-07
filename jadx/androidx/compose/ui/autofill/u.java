package androidx.compose.ui.autofill;

import androidx.compose.runtime.internal.y0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AutofillTree.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "\n        Use the new semantics-based Autofill APIs androidx.compose.ui.autofill.ContentType and\n        androidx.compose.ui.autofill.ContentDataType instead.\n        ")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/autofill/u;", "", "<init>", "()V", "Landroidx/compose/ui/autofill/s;", "autofillNode", "", "c", "(Landroidx/compose/ui/autofill/s;)V", "", "id", "", "value", "b", "(ILjava/lang/String;)Lkotlin/Unit;", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "children", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31749b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<Integer, s> f31750a = new LinkedHashMap();

    @qd.l
    public final Map<Integer, s> a() {
        return this.f31750a;
    }

    @qd.m
    public final Unit b(int i10, @qd.l String str) {
        Function1<String, Unit> function1D;
        s sVar = this.f31750a.get(Integer.valueOf(i10));
        if (sVar == null || (function1D = sVar.d()) == null) {
            return null;
        }
        function1D.invoke(str);
        return Unit.f107790a;
    }

    public final void c(@qd.l s sVar) {
        this.f31750a.put(Integer.valueOf(sVar.c()), sVar);
    }
}