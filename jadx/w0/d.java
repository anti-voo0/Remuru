package w0;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.collection.j0;
import androidx.compose.runtime.internal.y0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: VectorResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0007\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R<\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00130\u0012j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0013`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, d2 = {"Lw0/d;", "", "<init>", "()V", "Lw0/d$b;", "key", "Lw0/d$a;", "b", "(Lw0/d$b;)Lw0/d$a;", "", "configChanges", "", "c", "(I)V", "imageVectorEntry", "d", "(Lw0/d$b;Lw0/d$a;)V", "a", "Ljava/util/HashMap;", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119290b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final HashMap<b, WeakReference<a>> f119291a = new HashMap<>();

    /* JADX INFO: compiled from: VectorResources.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lw0/d$a;", "", "Landroidx/compose/ui/graphics/vector/d;", "imageVector", "", "configFlags", "<init>", "(Landroidx/compose/ui/graphics/vector/d;I)V", "a", "()Landroidx/compose/ui/graphics/vector/d;", "b", "()I", "c", "(Landroidx/compose/ui/graphics/vector/d;I)Lw0/d$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/vector/d;", "f", "I", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f119292c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final androidx.compose.ui.graphics.vector.d f119293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f119294b;

        public a(@l androidx.compose.ui.graphics.vector.d dVar, int i10) {
            this.f119293a = dVar;
            this.f119294b = i10;
        }

        public static a d(a aVar, androidx.compose.ui.graphics.vector.d dVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                dVar = aVar.f119293a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f119294b;
            }
            aVar.getClass();
            return new a(dVar, i10);
        }

        @l
        public final androidx.compose.ui.graphics.vector.d a() {
            return this.f119293a;
        }

        public final int b() {
            return this.f119294b;
        }

        @l
        public final a c(@l androidx.compose.ui.graphics.vector.d dVar, int i10) {
            return new a(dVar, i10);
        }

        public final int e() {
            return this.f119294b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f119293a, aVar.f119293a) && this.f119294b == aVar.f119294b;
        }

        @l
        public final androidx.compose.ui.graphics.vector.d f() {
            return this.f119293a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f119294b) + (this.f119293a.hashCode() * 31);
        }

        @l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
            sb2.append(this.f119293a);
            sb2.append(", configFlags=");
            return j0.a(sb2, this.f119294b, ')');
        }
    }

    /* JADX INFO: compiled from: VectorResources.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\t\u001a\u00060\u0002R\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\r\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002R\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Lw0/d$b;", "", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "theme", "", "id", "<init>", "(Landroid/content/res/Resources$Theme;I)V", "a", "()Landroid/content/res/Resources$Theme;", "b", "()I", "c", "(Landroid/content/res/Resources$Theme;I)Lw0/d$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/res/Resources$Theme;", "f", "I", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f119295c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Resources.Theme f119296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f119297b;

        public b(@l Resources.Theme theme, int i10) {
            this.f119296a = theme;
            this.f119297b = i10;
        }

        public static b d(b bVar, Resources.Theme theme, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                theme = bVar.f119296a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f119297b;
            }
            bVar.getClass();
            return new b(theme, i10);
        }

        @l
        public final Resources.Theme a() {
            return this.f119296a;
        }

        public final int b() {
            return this.f119297b;
        }

        @l
        public final b c(@l Resources.Theme theme, int i10) {
            return new b(theme, i10);
        }

        public final int e() {
            return this.f119297b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f119296a, bVar.f119296a) && this.f119297b == bVar.f119297b;
        }

        @l
        public final Resources.Theme f() {
            return this.f119296a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f119297b) + (this.f119296a.hashCode() * 31);
        }

        @l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Key(theme=");
            sb2.append(this.f119296a);
            sb2.append(", id=");
            return j0.a(sb2, this.f119297b, ')');
        }
    }

    public final void a() {
        this.f119291a.clear();
    }

    @m
    public final a b(@l b bVar) {
        WeakReference<a> weakReference = this.f119291a.get(bVar);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void c(int i10) {
        Iterator<Map.Entry<b, WeakReference<a>>> it = this.f119291a.entrySet().iterator();
        while (it.hasNext()) {
            a aVar = it.next().getValue().get();
            if (aVar == null || Configuration.needNewResources(i10, aVar.e())) {
                it.remove();
            }
        }
    }

    public final void d(@l b bVar, @l a aVar) {
        this.f119291a.put(bVar, new WeakReference<>(aVar));
    }
}