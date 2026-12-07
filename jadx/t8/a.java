package t8;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.configs.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AddressLanguage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lt8/a;", "", "<init>", "()V", "", "language", "fallback", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f118781a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f118782b = 0;

    private a() {
    }

    @l
    public final String a(@l String language) {
        Intrinsics.p(language, "language");
        return StringsKt.H2(language, "zh", true) ? "zh-CN" : "en";
    }

    @l
    public final String b(@m String str, @l String fallback) {
        Intrinsics.p(fallback, "fallback");
        return (str == null || StringsKt.O3(str)) ? fallback : d.a.c(str) ? str : "en";
    }
}