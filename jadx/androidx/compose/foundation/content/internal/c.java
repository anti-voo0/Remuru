package androidx.compose.foundation.content.internal;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ReceiveContentConfiguration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/content/internal/c;", "", "<init>", "()V", "Lv/h;", "transferableContent", "", "b", "(Lv/h;)Z", "Lv/e;", "a", "()Lv/e;", "receiveContentListener", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f7860a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7861b = 0;

    /* JADX INFO: compiled from: ReceiveContentConfiguration.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/content/internal/c$a;", "", "<init>", "()V", "Lv/e;", "receiveContentListener", "Landroidx/compose/foundation/content/internal/c;", "a", "(Lv/e;)Landroidx/compose/foundation/content/internal/c;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final c a(@l v.e eVar) {
            return new d(eVar);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @l
    public abstract v.e a();

    public final boolean b(@l v.h hVar) {
        return !Intrinsics.g(a().c(hVar), hVar);
    }
}