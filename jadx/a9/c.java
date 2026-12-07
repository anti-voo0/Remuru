package a9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.m;

/* JADX INFO: compiled from: FileMessage.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "", "a", "(Ljava/lang/String;)Z", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final boolean a(@m String str) {
        return Intrinsics.g(str, d.IMAGE.c()) || Intrinsics.g(str, d.IMAGE_V2.c());
    }
}