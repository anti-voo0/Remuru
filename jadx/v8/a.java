package v8;

import android.content.Context;
import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.common.configs.log.e;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.log4j.Logger;
import qd.l;
import qd.m;
import w8.d;
import wb.f;

/* JADX INFO: compiled from: ThirdPartChannelManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001)B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u000b2\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0015¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0015¢\u0006\u0004\b'\u0010\u0017J\u001f\u0010)\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010/R\u0016\u00102\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u00101R2\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00103R2\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00108\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00109¨\u0006;"}, d2 = {"Lv8/a;", "Lw8/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "", "Lw8/b;", "Lkotlin/collections/HashMap;", "channelMap", "", "m", "(Ljava/util/HashMap;)V", "Lv8/a$a;", "callback", "o", "(Lv8/a$a;)Lv8/a;", "k", "()V", "l", "", "j", "()Z", "i", "", "b", "()I", "channelName", "d", "(Ljava/lang/String;)Lw8/b;", "g", "Lw8/d;", "refreshCallback", "n", "(Lw8/d;)Lv8/a;", "singleChannelMode", "p", "(Z)Lv8/a;", "f", "vendorChannel", "a", "(Ljava/lang/String;Lw8/b;)V", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Lorg/apache/log4j/Logger;", "Lorg/apache/log4j/Logger;", "logger", "Z", "mSingleChannelMode", "Ljava/util/HashMap;", "mVendorChannelRegisterHash", "e", "mVendorChannelHash", "I", "mVendorNeedRefreshCallback", "Lv8/a$a;", "mTokenUpdateCallback", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nThirdPartChannelManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThirdPartChannelManager.kt\ncom/sand/airdroidkid/common/components/thirdpart_channel/ThirdPartChannelManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1#2:135\n1788#3,4:136\n*S KotlinDebug\n*F\n+ 1 ThirdPartChannelManager.kt\ncom/sand/airdroidkid/common/components/thirdpart_channel/ThirdPartChannelManager\n*L\n59#1:136,4\n*E\n"})
@f
public final class a implements w8.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f119250h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Context f119251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Logger f119252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f119253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private HashMap<String, w8.b> f119254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private HashMap<String, w8.b> f119255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f119256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private InterfaceC1331a f119257g;

    /* JADX INFO: renamed from: v8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThirdPartChannelManager.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lv8/a$a;", "", "", "channelName", "", "a", "(Ljava/lang/String;)V", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface InterfaceC1331a {
        void a(@l String str);
    }

    @wb.a
    public a(@l Context context) {
        Intrinsics.p(context, "context");
        this.f119251a = context;
        this.f119252b = e.c.f("ThirdPartChannelManager");
        this.f119253c = true;
        this.f119254d = new HashMap<>();
        this.f119255e = new HashMap<>();
    }

    public static /* synthetic */ w8.b e(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return aVar.d(str);
    }

    public static /* synthetic */ w8.b h(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return aVar.g(str);
    }

    @Override // w8.a
    public void a(@l String channelName, @l w8.b vendorChannel) {
        Intrinsics.p(channelName, "channelName");
        Intrinsics.p(vendorChannel, "vendorChannel");
        this.f119252b.debug("addVendorChannel ".concat(channelName));
        if (!this.f119253c || this.f119255e.size() <= 0) {
            this.f119255e.put(channelName, vendorChannel);
            InterfaceC1331a interfaceC1331a = this.f119257g;
            if (interfaceC1331a != null) {
                interfaceC1331a.a(channelName);
                return;
            }
            return;
        }
        this.f119252b.debug("Using singleChannelMode, by pass " + channelName + " channel");
    }

    public final int b() {
        return this.f119255e.size();
    }

    @l
    public final Context c() {
        return this.f119251a;
    }

    @m
    public final w8.b d(@m String str) {
        if (str == null) {
            Collection<w8.b> collectionValues = this.f119254d.values();
            Intrinsics.o(collectionValues, "<get-values>(...)");
            return (w8.b) CollectionsKt.E2(collectionValues);
        }
        if (this.f119254d.keySet().contains(str)) {
            return this.f119254d.get(str);
        }
        return null;
    }

    public final boolean f() {
        return this.f119253c;
    }

    @m
    public final w8.b g(@m String str) {
        if (str == null) {
            Collection<w8.b> collectionValues = this.f119255e.values();
            Intrinsics.o(collectionValues, "<get-values>(...)");
            return (w8.b) CollectionsKt.E2(collectionValues);
        }
        if (this.f119255e.keySet().contains(str)) {
            return this.f119255e.get(str);
        }
        return null;
    }

    public final boolean i() {
        return this.f119255e.size() > 0;
    }

    public final boolean j() {
        int i10;
        Collection<w8.b> collectionValues = this.f119254d.values();
        Intrinsics.o(collectionValues, "<get-values>(...)");
        Collection<w8.b> collection = collectionValues;
        if (collection.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it = collection.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (((w8.b) it.next()).c() && (i10 = i10 + 1) < 0) {
                    CollectionsKt.a0();
                    throw null;
                }
            }
        }
        if (i10 == 0) {
            return true;
        }
        return this.f119253c ? true ^ this.f119255e.isEmpty() : this.f119255e.size() >= i10;
    }

    public final void k() {
        for (String str : this.f119254d.keySet()) {
            w8.b bVar = this.f119254d.get(str);
            Intrinsics.n(bVar, "null cannot be cast to non-null type com.sand.airdroidkid.common.components.thirdpart_channel.base.interf.VendorChannelInterface");
            w8.b bVar2 = bVar;
            this.f119252b.debug("[launchGetToken]key:" + str + ", vendorChannel:" + bVar2 + ", vendorChannel.isAvailable():" + bVar2.c());
            if (bVar2.c()) {
                bVar2.e(this, str);
                bVar2.l();
            } else {
                this.f119252b.warn(bVar2.b() + " is not available!");
            }
        }
    }

    public final void l() {
        Iterator<String> it = this.f119254d.keySet().iterator();
        while (it.hasNext()) {
            w8.b bVar = this.f119254d.get(it.next());
            Intrinsics.n(bVar, "null cannot be cast to non-null type com.sand.airdroidkid.common.components.thirdpart_channel.base.interf.VendorChannelInterface");
            bVar.c();
        }
    }

    public final void m(@l HashMap<String, w8.b> channelMap) {
        Intrinsics.p(channelMap, "channelMap");
        for (String str : channelMap.keySet()) {
            HashMap<String, w8.b> map = this.f119254d;
            w8.b bVar = channelMap.get(str);
            Intrinsics.n(bVar, "null cannot be cast to non-null type com.sand.airdroidkid.common.components.thirdpart_channel.base.interf.VendorChannelInterface");
            map.put(str, bVar);
        }
    }

    @l
    public final a n(@l d refreshCallback) {
        Intrinsics.p(refreshCallback, "refreshCallback");
        Iterator<String> it = this.f119255e.keySet().iterator();
        while (it.hasNext()) {
            w8.b bVar = this.f119255e.get(it.next());
            Intrinsics.n(bVar, "null cannot be cast to non-null type com.sand.airdroidkid.common.components.thirdpart_channel.base.interf.VendorChannelInterface");
            bVar.c();
        }
        return this;
    }

    @l
    public final a o(@l InterfaceC1331a callback) {
        Intrinsics.p(callback, "callback");
        this.f119257g = callback;
        return this;
    }

    @l
    public final a p(boolean z10) {
        this.f119253c = z10;
        return this;
    }
}