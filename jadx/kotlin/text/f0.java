package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringBuilderJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lkotlin/text/f0;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "LINE_SEPARATOR", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f0 f108826a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final String f108827b;

    static {
        String property = System.getProperty("line.separator");
        Intrinsics.m(property);
        f108827b = property;
    }

    private f0() {
    }
}