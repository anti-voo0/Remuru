package coil3.util;

import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: mimeTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcoil3/util/z;", "", "<init>", "()V", "", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "extension", "a", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@j4.c
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z f69671a = new z();

    private z() {
    }

    @qd.m
    public final String a(@qd.l String str) {
        if (StringsKt.O3(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        String strA = b0.a(lowerCase);
        return strA == null ? (String) a0.f69620a.get(lowerCase) : strA;
    }

    @qd.m
    public final String b(@qd.l String str) {
        if (StringsKt.O3(str)) {
            return null;
        }
        return a(StringsKt.N5(StringsKt.P5(StringsKt.X5(StringsKt.X5(str, MqttTopicFilter.MULTI_LEVEL_WILDCARD, null, 2, null), '?', null, 2, null), '/', null, 2, null), org.apache.commons.io.j.f116242a, ""));
    }
}