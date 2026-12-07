package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsProperties.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\b¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/semantics/g0;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/j0;", "", "b", "Landroidx/compose/ui/semantics/j0;", "()Landroidx/compose/ui/semantics/j0;", "TestTagsAsResourceId", "", "c", "a", "AccessibilityClassName", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsProperties.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.android.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesAndroid\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,96:1\n515#2:97\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.android.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesAndroid\n*L\n30#1:97\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final g0 f35955a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final j0<Boolean> f35956b = new j0<>("TestTagsAsResourceId", false, b.f35960b, null, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j0<String> f35957c = new j0<>("AccessibilityClassName", true, a.f35959b, null, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f35958d = 8;

    /* JADX INFO: compiled from: SemanticsProperties.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35959b = new a(2);

        a() {
            super(2);
        }

        public final String d(String str, String str2) {
            return str;
        }

        @Override // kotlin.jvm.functions.Function2
        public String invoke(String str, String str2) {
            return str;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Ljava/lang/Boolean;Z)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function2<Boolean, Boolean, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35960b = new b(2);

        b() {
            super(2);
        }

        public final Boolean d(Boolean bool, boolean z10) {
            return bool;
        }

        @Override // kotlin.jvm.functions.Function2
        public Boolean invoke(Boolean bool, Boolean bool2) {
            Boolean bool3 = bool;
            bool2.booleanValue();
            return bool3;
        }
    }

    private g0() {
    }

    @qd.l
    public final j0<String> a() {
        return f35957c;
    }

    @qd.l
    public final j0<Boolean> b() {
        return f35956b;
    }
}