package kotlin.enums;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: EnumEntries.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u001a(\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "T", "Lkotlin/enums/EnumEntries;", "a", "()Lkotlin/enums/EnumEntries;", "E", "Lkotlin/Function0;", "", "entriesProvider", "b", "(Lkotlin/jvm/functions/Function0;)Lkotlin/enums/EnumEntries;", "entries", "c", "([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class EnumEntriesKt {
    /* JADX WARN: Multi-variable type inference failed */
    @SinceKotlin(version = "2.0")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final /* synthetic */ <T extends Enum<T>> EnumEntries<T> a() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @SinceKotlin(version = "1.8")
    @l
    @PublishedApi
    public static final <E extends Enum<E>> EnumEntries<E> b(@l Function0<E[]> entriesProvider) {
        Intrinsics.p(entriesProvider, "entriesProvider");
        return new a(entriesProvider.invoke());
    }

    @SinceKotlin(version = "1.8")
    @l
    @PublishedApi
    public static final <E extends Enum<E>> EnumEntries<E> c(@l E[] entries) {
        Intrinsics.p(entries, "entries");
        return new a(entries);
    }
}