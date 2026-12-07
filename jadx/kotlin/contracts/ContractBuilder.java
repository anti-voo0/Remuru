package kotlin.contracts;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.ContractsDsl;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ContractBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@ContractsDsl
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0015\u001a\u00020\u0014*\u00020\u00132\u0006\u0010\u0005\u001a\u00020\bH§\u0004¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0018\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u000b*\u00020\u00132\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH§\u0004¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lkotlin/contracts/ContractBuilder;", "", "Lkotlin/contracts/Returns;", "b", "()Lkotlin/contracts/Returns;", "value", "c", "(Ljava/lang/Object;)Lkotlin/contracts/Returns;", "Lkotlin/contracts/ReturnsNotNull;", "d", "()Lkotlin/contracts/ReturnsNotNull;", "R", "Lkotlin/Function;", "lambda", "Lkotlin/contracts/InvocationKind;", "kind", "Lkotlin/contracts/CallsInPlace;", "e", "(Lkotlin/Function;Lkotlin/contracts/InvocationKind;)Lkotlin/contracts/CallsInPlace;", "", "", "f", "(ZLkotlin/contracts/ReturnsNotNull;)V", "Lkotlin/contracts/HoldsIn;", "a", "(ZLkotlin/Function;)Lkotlin/contracts/HoldsIn;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalContracts
public interface ContractBuilder {

    /* JADX INFO: compiled from: ContractBuilder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CallsInPlace a(ContractBuilder contractBuilder, Function function, InvocationKind invocationKind, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
            }
            if ((i10 & 2) != 0) {
                invocationKind = InvocationKind.UNKNOWN;
            }
            return contractBuilder.e(function, invocationKind);
        }
    }

    @ExperimentalExtendedContracts
    @ContractsDsl
    @l
    <R> HoldsIn a(boolean z10, @l Function<? extends R> function);

    @ContractsDsl
    @l
    Returns b();

    @ContractsDsl
    @l
    Returns c(@m Object obj);

    @ContractsDsl
    @l
    ReturnsNotNull d();

    @ContractsDsl
    @l
    <R> CallsInPlace e(@l Function<? extends R> function, @l InvocationKind invocationKind);

    @ExperimentalExtendedContracts
    @ContractsDsl
    void f(boolean z10, @l ReturnsNotNull returnsNotNull);
}