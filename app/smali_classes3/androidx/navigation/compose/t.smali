.class public final Landroidx/navigation/compose/t;
.super Ljava/lang/Object;
.source "NavGraphBuilder.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavGraphBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n115#2:734\n115#2:739\n115#2:744\n115#2:749\n115#2:760\n115#2:765\n1863#3,2:735\n1863#3,2:737\n1863#3,2:740\n1863#3,2:742\n1863#3,2:745\n1863#3,2:747\n1863#3,2:750\n1863#3,2:752\n1863#3,2:754\n1863#3,2:756\n1863#3,2:758\n1863#3,2:761\n1863#3,2:763\n1863#3,2:767\n1#4:766\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n*L\n56#1:734\n106#1:739\n159#1:744\n266#1:749\n666#1:760\n724#1:765\n59#1:735,2\n62#1:737,2\n108#1:740,2\n109#1:742,2\n161#1:745,2\n162#1:747,2\n272#1:750,2\n400#1:752,2\n401#1:754,2\n517#1:756,2\n632#1:758,2\n672#1:761,2\n673#1:763,2\n730#1:767,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001aT\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032\u0017\u0010\u000c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0087\u0002\u0010\u001a\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122\"\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0002\u0008\u0012H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u00af\u0002\u0010\u001e\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122\"\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u00c7\u0002\u0010&\u001a\u00020\n\"\n\u0008\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\n\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122$\u0008\u0008\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0002\u0008\u0012H\u0086\u0008\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u00ce\u0002\u0010)\u001a\u00020\n\"\u0008\u0008\u0000\u0010!*\u00020 *\u00020\u00002\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000(2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\"\u0010\u000c\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0018\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008)\u0010*\u001a\\\u0010-\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012H\u0007\u00a2\u0006\u0004\u0008-\u0010.\u001a\u00f0\u0001\u0010/\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032#\u0008\u0002\u0010\u0013\u001a\u001d\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122#\u0008\u0002\u0010\u0015\u001a\u001d\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122#\u0008\u0002\u0010\u0016\u001a\u001d\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122#\u0008\u0002\u0010\u0017\u001a\u001d\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012H\u0007\u00a2\u0006\u0004\u0008/\u00100\u001a\u00ac\u0002\u00101\u001a\u00020\n*\u00020\u00002\u0006\u0010+\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u0011\u00a2\u0006\u0002\u0008\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u00081\u00102\u001a\u00c8\u0002\u00103\u001a\u00020\n\"\n\u0008\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\n\u0010+\u001a\u0006\u0012\u0002\u0008\u00030(2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\n\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\u0019\u0008\u0008\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012H\u0086\u0008\u00a2\u0006\u0004\u00083\u00104\u001a\u00cf\u0002\u00105\u001a\u00020\n\"\u0008\u0008\u0000\u0010!*\u00020 *\u00020\u00002\n\u0010+\u001a\u0006\u0012\u0002\u0008\u00030(2\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000(2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u00085\u00106\u001a\u00c4\u0002\u00107\u001a\u00020\n\"\n\u0008\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u0006\u0010+\u001a\u00020 2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\n\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\n\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\u0019\u0008\u0008\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012H\u0086\u0008\u00a2\u0006\u0004\u00087\u00108\u001a\u00cb\u0002\u00109\u001a\u00020\n\"\u0008\u0008\u0000\u0010!*\u00020 *\u00020\u00002\u0006\u0010+\u001a\u00020 2\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000(2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032(\u0008\u0002\u0010\u0013\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0015\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0016\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0010\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u0017\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u0014\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122(\u0008\u0002\u0010\u001d\u001a\"\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000f\u0012\u000b\u0012\t\u0018\u00010\u001c\u00a2\u0006\u0002\u0008\u0011\u0018\u00010\u0008\u00a2\u0006\u0002\u0008\u00122\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u00089\u0010:\u001a\\\u0010=\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0008\u0002\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032\u0008\u0008\u0002\u0010<\u001a\u00020;2\u0017\u0010\u000c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0004\u0008=\u0010>\u001at\u0010?\u001a\u00020\n\"\n\u0008\u0000\u0010!\u0018\u0001*\u00020 *\u00020\u00002\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032\u0008\u0008\u0002\u0010<\u001a\u00020;2\u0019\u0008\u0008\u0010\u000c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000bH\u0086\u0008\u00a2\u0006\u0004\u0008?\u0010@\u001a{\u0010A\u001a\u00020\n\"\u0008\u0008\u0000\u0010!*\u00020 *\u00020\u00002\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00028\u00000(2\u001d\u0008\u0002\u0010%\u001a\u0017\u0012\u0004\u0012\u00020#\u0012\r\u0012\u000b\u0012\u0002\u0008\u00030$\u00a2\u0006\u0002\u0008\u00110\"2\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00032\u0008\u0008\u0002\u0010<\u001a\u00020;2\u0017\u0010\u000c\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008\u00a2\u0006\u0002\u0008\u000b\u00a2\u0006\u0004\u0008A\u0010B\u00a8\u0006C"
    }
    d2 = {
        "Landroidx/navigation/i2;",
        "",
        "route",
        "",
        "Landroidx/navigation/c0;",
        "arguments",
        "Landroidx/navigation/q1;",
        "deepLinks",
        "Lkotlin/Function1;",
        "Landroidx/navigation/p0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "c",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V",
        "Landroidx/compose/animation/m;",
        "Landroidx/compose/animation/n0;",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "Lkotlin/ExtensionFunctionType;",
        "enterTransition",
        "Landroidx/compose/animation/p0;",
        "exitTransition",
        "popEnterTransition",
        "popExitTransition",
        "Lkotlin/Function2;",
        "Landroidx/compose/animation/k;",
        "b",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "Landroidx/compose/animation/l2;",
        "sizeTransform",
        "a",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "",
        "T",
        "",
        "Lkotlin/reflect/KType;",
        "Landroidx/navigation/g3;",
        "typeMap",
        "d",
        "(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "Lkotlin/reflect/KClass;",
        "e",
        "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V",
        "startDestination",
        "builder",
        "s",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V",
        "t",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "u",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "v",
        "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "w",
        "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "q",
        "(Landroidx/navigation/i2;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "r",
        "(Landroidx/navigation/i2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/window/l;",
        "dialogProperties",
        "k",
        "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V",
        "l",
        "(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V",
        "m",
        "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V",
        "navigation-compose_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nNavGraphBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,733:1\n115#2:734\n115#2:739\n115#2:744\n115#2:749\n115#2:760\n115#2:765\n1863#3,2:735\n1863#3,2:737\n1863#3,2:740\n1863#3,2:742\n1863#3,2:745\n1863#3,2:747\n1863#3,2:750\n1863#3,2:752\n1863#3,2:754\n1863#3,2:756\n1863#3,2:758\n1863#3,2:761\n1863#3,2:763\n1863#3,2:767\n1#4:766\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n*L\n56#1:734\n106#1:739\n159#1:744\n266#1:749\n666#1:760\n724#1:765\n59#1:735,2\n62#1:737,2\n108#1:740,2\n109#1:742,2\n161#1:745,2\n162#1:747,2\n272#1:750,2\n400#1:752,2\n401#1:754,2\n517#1:756,2\n632#1:758,2\n672#1:761,2\n673#1:763,2\n730#1:767,2\n*E\n"
    }
.end annotation


# direct methods
.method public static A(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    move-object v5, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v5, p3

    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 15
    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 19
    move-object v6, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v6, p4

    .line 23
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_2

    .line 28
    move-object v7, v2

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-object/from16 v7, p5

    .line 32
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 34
    if-eqz v1, :cond_3

    .line 36
    move-object v8, v2

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move-object/from16 v8, p6

    .line 40
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_4

    .line 44
    move-object v9, v7

    .line 45
    goto :goto_4

    .line 46
    :cond_4
    move-object/from16 v9, p7

    .line 48
    :goto_4
    and-int/lit16 v0, v0, 0x80

    .line 50
    if-eqz v0, :cond_5

    .line 52
    move-object v10, v8

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-object/from16 v10, p8

    .line 56
    :goto_5
    const/4 v11, 0x0

    .line 57
    move-object v2, p0

    .line 58
    move-object v3, p1

    .line 59
    move-object v4, p2

    .line 60
    move-object/from16 v12, p9

    .line 62
    invoke-static/range {v2 .. v12}, Landroidx/navigation/compose/t;->u(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 65
    return-void
.end method

.method public static B(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    move-object v5, v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object/from16 v5, p3

    .line 13
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 15
    if-eqz v1, :cond_1

    .line 17
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 19
    move-object v6, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v6, p4

    .line 23
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 25
    const/4 v2, 0x0

    .line 26
    if-eqz v1, :cond_2

    .line 28
    move-object v7, v2

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-object/from16 v7, p5

    .line 32
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 34
    if-eqz v1, :cond_3

    .line 36
    move-object v8, v2

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move-object/from16 v8, p6

    .line 40
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 42
    if-eqz v1, :cond_4

    .line 44
    move-object v9, v7

    .line 45
    goto :goto_4

    .line 46
    :cond_4
    move-object/from16 v9, p7

    .line 48
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 50
    if-eqz v1, :cond_5

    .line 52
    move-object v10, v8

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    move-object/from16 v10, p8

    .line 56
    :goto_5
    and-int/lit16 v0, v0, 0x100

    .line 58
    if-eqz v0, :cond_6

    .line 60
    move-object v11, v2

    .line 61
    move-object v3, p1

    .line 62
    move-object v4, p2

    .line 63
    move-object/from16 v12, p10

    .line 65
    move-object v2, p0

    .line 66
    goto :goto_6

    .line 67
    :cond_6
    move-object/from16 v11, p9

    .line 69
    move-object v2, p0

    .line 70
    move-object v3, p1

    .line 71
    move-object v4, p2

    .line 72
    move-object/from16 v12, p10

    .line 74
    :goto_6
    invoke-static/range {v2 .. v12}, Landroidx/navigation/compose/t;->u(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 77
    return-void
.end method

.method public static C(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p10, 0x2

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    :cond_0
    and-int/lit8 p0, p10, 0x4

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static D(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 10
    move-result-object v1

    .line 11
    move-object v5, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object/from16 v5, p3

    .line 15
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 17
    if-eqz v1, :cond_1

    .line 19
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 21
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object/from16 v6, p4

    .line 25
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_2

    .line 30
    move-object v7, v2

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move-object/from16 v7, p5

    .line 34
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 36
    if-eqz v1, :cond_3

    .line 38
    move-object v8, v2

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    move-object/from16 v8, p6

    .line 42
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 44
    if-eqz v1, :cond_4

    .line 46
    move-object v9, v7

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v9, p7

    .line 50
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_5

    .line 54
    move-object v10, v8

    .line 55
    goto :goto_5

    .line 56
    :cond_5
    move-object/from16 v10, p8

    .line 58
    :goto_5
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_6

    .line 62
    move-object v11, v2

    .line 63
    move-object v3, p1

    .line 64
    move-object v4, p2

    .line 65
    move-object/from16 v12, p10

    .line 67
    move-object v2, p0

    .line 68
    goto :goto_6

    .line 69
    :cond_6
    move-object/from16 v11, p9

    .line 71
    move-object v2, p0

    .line 72
    move-object v3, p1

    .line 73
    move-object v4, p2

    .line 74
    move-object/from16 v12, p10

    .line 76
    :goto_6
    invoke-static/range {v2 .. v12}, Landroidx/navigation/compose/t;->w(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 79
    return-void
.end method

.method public static final a(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/i2;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/navigation/c0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/animation/k;",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/f;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/e;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/e;

    .line 15
    invoke-direct {v0, v1, p1, p9}, Landroidx/navigation/compose/f;-><init>(Landroidx/navigation/compose/e;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V

    .line 18
    check-cast p2, Ljava/lang/Iterable;

    .line 20
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroidx/navigation/c0;

    .line 36
    invoke-virtual {p2}, Landroidx/navigation/c0;->a()Ljava/lang/String;

    .line 39
    move-result-object p9

    .line 40
    invoke-virtual {p2}, Landroidx/navigation/c0;->b()Landroidx/navigation/k0;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {v0, p9, p2}, Landroidx/navigation/c2;->b(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    check-cast p3, Ljava/lang/Iterable;

    .line 50
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object p1

    .line 54
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Landroidx/navigation/q1;

    .line 66
    invoke-virtual {v0, p2}, Landroidx/navigation/c2;->e(Landroidx/navigation/q1;)V

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v0, p4}, Landroidx/navigation/compose/f;->x(Lkotlin/jvm/functions/Function1;)V

    .line 73
    invoke-virtual {v0, p5}, Landroidx/navigation/compose/f;->y(Lkotlin/jvm/functions/Function1;)V

    .line 76
    invoke-virtual {v0, p6}, Landroidx/navigation/compose/f;->z(Lkotlin/jvm/functions/Function1;)V

    .line 79
    invoke-virtual {v0, p7}, Landroidx/navigation/compose/f;->A(Lkotlin/jvm/functions/Function1;)V

    .line 82
    invoke-virtual {v0, p8}, Landroidx/navigation/compose/f;->B(Lkotlin/jvm/functions/Function1;)V

    .line 85
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->u(Landroidx/navigation/c2;)V

    .line 88
    return-void
.end method

.method public static final synthetic b(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of composable builder that supports sizeTransform"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/f;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/e;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/e;

    .line 15
    invoke-direct {v0, v1, p1, p8}, Landroidx/navigation/compose/f;-><init>(Landroidx/navigation/compose/e;Ljava/lang/String;Lkotlin/jvm/functions/Function4;)V

    .line 18
    check-cast p2, Ljava/lang/Iterable;

    .line 20
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroidx/navigation/c0;

    .line 36
    invoke-virtual {p2}, Landroidx/navigation/c0;->a()Ljava/lang/String;

    .line 39
    move-result-object p8

    .line 40
    invoke-virtual {p2}, Landroidx/navigation/c0;->b()Landroidx/navigation/k0;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {v0, p8, p2}, Landroidx/navigation/c2;->b(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    check-cast p3, Ljava/lang/Iterable;

    .line 50
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object p1

    .line 54
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Landroidx/navigation/q1;

    .line 66
    invoke-virtual {v0, p2}, Landroidx/navigation/c2;->e(Landroidx/navigation/q1;)V

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {v0, p4}, Landroidx/navigation/compose/f;->x(Lkotlin/jvm/functions/Function1;)V

    .line 73
    invoke-virtual {v0, p5}, Landroidx/navigation/compose/f;->y(Lkotlin/jvm/functions/Function1;)V

    .line 76
    invoke-virtual {v0, p6}, Landroidx/navigation/compose/f;->z(Lkotlin/jvm/functions/Function1;)V

    .line 79
    invoke-virtual {v0, p7}, Landroidx/navigation/compose/f;->A(Lkotlin/jvm/functions/Function1;)V

    .line 82
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->u(Landroidx/navigation/c2;)V

    .line 85
    return-void
.end method

.method public static final c(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V
    .locals 5
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of composable builder that supports AnimatedContent"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/e$b;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/e;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/e;

    .line 15
    new-instance v2, Landroidx/navigation/compose/t$a;

    .line 17
    invoke-direct {v2, p4}, Landroidx/navigation/compose/t$a;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 20
    new-instance p4, Landroidx/compose/runtime/internal/z;

    .line 22
    const v3, -0x5a6902e9

    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-direct {p4, v3, v4, v2}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 29
    invoke-direct {v0, v1, p4}, Landroidx/navigation/compose/e$b;-><init>(Landroidx/navigation/compose/e;Lkotlin/jvm/functions/Function4;)V

    .line 32
    invoke-virtual {v0, p1}, Landroidx/navigation/a2;->s0(Ljava/lang/String;)V

    .line 35
    check-cast p2, Ljava/lang/Iterable;

    .line 37
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    move-result-object p1

    .line 41
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    move-result p2

    .line 45
    if-eqz p2, :cond_0

    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    move-result-object p2

    .line 51
    check-cast p2, Landroidx/navigation/c0;

    .line 53
    invoke-virtual {p2}, Landroidx/navigation/c0;->a()Ljava/lang/String;

    .line 56
    move-result-object p4

    .line 57
    invoke-virtual {p2}, Landroidx/navigation/c0;->b()Landroidx/navigation/k0;

    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {v0, p4, p2}, Landroidx/navigation/a2;->c(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    check-cast p3, Ljava/lang/Iterable;

    .line 67
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 70
    move-result-object p1

    .line 71
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_1

    .line 77
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 80
    move-result-object p2

    .line 81
    check-cast p2, Landroidx/navigation/q1;

    .line 83
    invoke-virtual {v0, p2}, Landroidx/navigation/a2;->e(Landroidx/navigation/q1;)V

    .line 86
    goto :goto_1

    .line 87
    :cond_1
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->r(Landroidx/navigation/a2;)V

    .line 90
    return-void
.end method

.method public static final d(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 0
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/animation/k;",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public static final e(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    .locals 3
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Lkotlin/reflect/KClass<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/animation/k;",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/f;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/e;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/e;

    .line 15
    invoke-direct {v0, v1, p1, p2, p9}, Landroidx/navigation/compose/f;-><init>(Landroidx/navigation/compose/e;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function4;)V

    .line 18
    check-cast p3, Ljava/lang/Iterable;

    .line 20
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroidx/navigation/q1;

    .line 36
    invoke-virtual {v0, p2}, Landroidx/navigation/c2;->e(Landroidx/navigation/q1;)V

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {v0, p4}, Landroidx/navigation/compose/f;->x(Lkotlin/jvm/functions/Function1;)V

    .line 43
    invoke-virtual {v0, p5}, Landroidx/navigation/compose/f;->y(Lkotlin/jvm/functions/Function1;)V

    .line 46
    invoke-virtual {v0, p6}, Landroidx/navigation/compose/f;->z(Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-virtual {v0, p7}, Landroidx/navigation/compose/f;->A(Lkotlin/jvm/functions/Function1;)V

    .line 52
    invoke-virtual {v0, p8}, Landroidx/navigation/compose/f;->B(Lkotlin/jvm/functions/Function1;)V

    .line 55
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->u(Landroidx/navigation/c2;)V

    .line 58
    return-void
.end method

.method public static f(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    :cond_0
    move-object v2, p2

    .line 10
    and-int/lit8 p2, v0, 0x4

    .line 12
    if-eqz p2, :cond_1

    .line 14
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 16
    :cond_1
    move-object v3, p3

    .line 17
    and-int/lit8 p2, v0, 0x8

    .line 19
    const/4 p3, 0x0

    .line 20
    if-eqz p2, :cond_2

    .line 22
    move-object v4, p3

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    move-object v4, p4

    .line 25
    :goto_0
    and-int/lit8 p2, v0, 0x10

    .line 27
    if-eqz p2, :cond_3

    .line 29
    move-object v5, p3

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    move-object v5, p5

    .line 32
    :goto_1
    and-int/lit8 p2, v0, 0x20

    .line 34
    if-eqz p2, :cond_4

    .line 36
    move-object v6, v4

    .line 37
    goto :goto_2

    .line 38
    :cond_4
    move-object/from16 v6, p6

    .line 40
    :goto_2
    and-int/lit8 p2, v0, 0x40

    .line 42
    if-eqz p2, :cond_5

    .line 44
    move-object v7, v5

    .line 45
    goto :goto_3

    .line 46
    :cond_5
    move-object/from16 v7, p7

    .line 48
    :goto_3
    and-int/lit16 p2, v0, 0x80

    .line 50
    if-eqz p2, :cond_6

    .line 52
    move-object v8, p3

    .line 53
    :goto_4
    move-object v0, p0

    .line 54
    move-object v1, p1

    .line 55
    move-object/from16 v9, p9

    .line 57
    goto :goto_5

    .line 58
    :cond_6
    move-object/from16 v8, p8

    .line 60
    goto :goto_4

    .line 61
    :goto_5
    invoke-static/range {v0 .. v9}, Landroidx/navigation/compose/t;->a(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 64
    return-void
.end method

.method public static g(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 9

    .prologue
    .line 1
    and-int/lit8 v0, p9, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    move-object v2, p2

    .line 8
    and-int/lit8 p2, p9, 0x4

    .line 10
    if-eqz p2, :cond_1

    .line 12
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p2, p9, 0x8

    .line 17
    const/4 p3, 0x0

    .line 18
    if-eqz p2, :cond_2

    .line 20
    move-object v4, p3

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    move-object v4, p4

    .line 23
    :goto_0
    and-int/lit8 p2, p9, 0x10

    .line 25
    if-eqz p2, :cond_3

    .line 27
    move-object v5, p3

    .line 28
    goto :goto_1

    .line 29
    :cond_3
    move-object v5, p5

    .line 30
    :goto_1
    and-int/lit8 p2, p9, 0x20

    .line 32
    if-eqz p2, :cond_4

    .line 34
    move-object v6, v4

    .line 35
    goto :goto_2

    .line 36
    :cond_4
    move-object v6, p6

    .line 37
    :goto_2
    and-int/lit8 p2, p9, 0x40

    .line 39
    if-eqz p2, :cond_5

    .line 41
    move-object v7, v5

    .line 42
    :goto_3
    move-object v0, p0

    .line 43
    move-object v1, p1

    .line 44
    move-object/from16 v8, p8

    .line 46
    goto :goto_4

    .line 47
    :cond_5
    move-object/from16 v7, p7

    .line 49
    goto :goto_3

    .line 50
    :goto_4
    invoke-static/range {v0 .. v8}, Landroidx/navigation/compose/t;->b(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 53
    return-void
.end method

.method public static h(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 13
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/navigation/compose/t;->c(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function3;)V

    .line 16
    return-void
.end method

.method public static i(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p9, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    :cond_0
    and-int/lit8 p0, p9, 0x2

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static j(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;ILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 10
    move-result-object p2

    .line 11
    :cond_0
    move-object v2, p2

    .line 12
    and-int/lit8 p2, v0, 0x4

    .line 14
    if-eqz p2, :cond_1

    .line 16
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 18
    :cond_1
    move-object v3, p3

    .line 19
    and-int/lit8 p2, v0, 0x8

    .line 21
    const/4 p3, 0x0

    .line 22
    if-eqz p2, :cond_2

    .line 24
    move-object v4, p3

    .line 25
    goto :goto_0

    .line 26
    :cond_2
    move-object v4, p4

    .line 27
    :goto_0
    and-int/lit8 p2, v0, 0x10

    .line 29
    if-eqz p2, :cond_3

    .line 31
    move-object v5, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_3
    move-object v5, p5

    .line 34
    :goto_1
    and-int/lit8 p2, v0, 0x20

    .line 36
    if-eqz p2, :cond_4

    .line 38
    move-object v6, v4

    .line 39
    goto :goto_2

    .line 40
    :cond_4
    move-object/from16 v6, p6

    .line 42
    :goto_2
    and-int/lit8 p2, v0, 0x40

    .line 44
    if-eqz p2, :cond_5

    .line 46
    move-object v7, v5

    .line 47
    goto :goto_3

    .line 48
    :cond_5
    move-object/from16 v7, p7

    .line 50
    :goto_3
    and-int/lit16 p2, v0, 0x80

    .line 52
    if-eqz p2, :cond_6

    .line 54
    move-object v8, p3

    .line 55
    :goto_4
    move-object v0, p0

    .line 56
    move-object v1, p1

    .line 57
    move-object/from16 v9, p9

    .line 59
    goto :goto_5

    .line 60
    :cond_6
    move-object/from16 v8, p8

    .line 62
    goto :goto_4

    .line 63
    :goto_5
    invoke-static/range {v0 .. v9}, Landroidx/navigation/compose/t;->e(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V

    .line 66
    return-void
.end method

.method public static final k(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V
    .locals 3
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/i2;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/navigation/c0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Landroidx/compose/ui/window/l;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/o;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/n;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/n;

    .line 15
    invoke-direct {v0, v1, p1, p4, p5}, Landroidx/navigation/compose/o;-><init>(Landroidx/navigation/compose/n;Ljava/lang/String;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V

    .line 18
    check-cast p2, Ljava/lang/Iterable;

    .line 20
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object p1

    .line 24
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 30
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroidx/navigation/c0;

    .line 36
    invoke-virtual {p2}, Landroidx/navigation/c0;->a()Ljava/lang/String;

    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p2}, Landroidx/navigation/c0;->b()Landroidx/navigation/k0;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {v0, p4, p2}, Landroidx/navigation/c2;->b(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    check-cast p3, Ljava/lang/Iterable;

    .line 50
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    move-result-object p1

    .line 54
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_1

    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    move-result-object p2

    .line 64
    check-cast p2, Landroidx/navigation/q1;

    .line 66
    invoke-virtual {v0, p2}, Landroidx/navigation/c2;->e(Landroidx/navigation/q1;)V

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->u(Landroidx/navigation/c2;)V

    .line 73
    return-void
.end method

.method public static final l(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Landroidx/compose/ui/window/l;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public static final m(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V
    .locals 6
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Lkotlin/reflect/KClass<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Landroidx/compose/ui/window/l;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/navigation/p0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/compose/o;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    const-class v2, Landroidx/navigation/compose/n;

    .line 9
    invoke-virtual {v1, v2}, Landroidx/navigation/u3;->e(Ljava/lang/Class;)Landroidx/navigation/t3;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/navigation/compose/n;

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    move-object v4, p4

    .line 18
    move-object v5, p5

    .line 19
    invoke-direct/range {v0 .. v5}, Landroidx/navigation/compose/o;-><init>(Landroidx/navigation/compose/n;Lkotlin/reflect/KClass;Ljava/util/Map;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V

    .line 22
    check-cast p3, Ljava/lang/Iterable;

    .line 24
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object p1

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_0

    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Landroidx/navigation/q1;

    .line 40
    invoke-virtual {v0, p2}, Landroidx/navigation/c2;->e(Landroidx/navigation/q1;)V

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/navigation/i2;->u(Landroidx/navigation/c2;)V

    .line 47
    return-void
.end method

.method public static n(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    move-object v2, p2

    .line 8
    and-int/lit8 p2, p6, 0x4

    .line 10
    if-eqz p2, :cond_1

    .line 12
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p2, p6, 0x8

    .line 17
    if-eqz p2, :cond_2

    .line 19
    new-instance v4, Landroidx/compose/ui/window/l;

    .line 21
    const/4 v8, 0x7

    .line 22
    const/4 v9, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    invoke-direct/range {v4 .. v9}, Landroidx/compose/ui/window/l;-><init>(ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    :goto_0
    move-object v0, p0

    .line 30
    move-object v1, p1

    .line 31
    move-object v5, p5

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v4, p4

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    invoke-static/range {v0 .. v5}, Landroidx/navigation/compose/t;->k(Landroidx/navigation/i2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V

    .line 38
    return-void
.end method

.method public static o(Landroidx/navigation/i2;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p5, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    :cond_0
    and-int/lit8 p0, p5, 0x2

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    and-int/lit8 p0, p5, 0x4

    .line 16
    if-eqz p0, :cond_2

    .line 18
    new-instance p1, Landroidx/compose/ui/window/l;

    .line 20
    const/4 p5, 0x7

    .line 21
    const/4 p6, 0x0

    .line 22
    const/4 p2, 0x0

    .line 23
    const/4 p3, 0x0

    .line 24
    const/4 p4, 0x0

    .line 25
    invoke-direct/range {p1 .. p6}, Landroidx/compose/ui/window/l;-><init>(ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 28
    :cond_2
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 31
    const/4 p0, 0x0

    .line 32
    throw p0
.end method

.method public static p(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    and-int/lit8 v0, p6, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    move-result-object p2

    .line 9
    :cond_0
    move-object v2, p2

    .line 10
    and-int/lit8 p2, p6, 0x4

    .line 12
    if-eqz p2, :cond_1

    .line 14
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 16
    :cond_1
    move-object v3, p3

    .line 17
    and-int/lit8 p2, p6, 0x8

    .line 19
    if-eqz p2, :cond_2

    .line 21
    new-instance v4, Landroidx/compose/ui/window/l;

    .line 23
    const/4 v8, 0x7

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    invoke-direct/range {v4 .. v9}, Landroidx/compose/ui/window/l;-><init>(ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 31
    :goto_0
    move-object v0, p0

    .line 32
    move-object v1, p1

    .line 33
    move-object v5, p5

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move-object v4, p4

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    invoke-static/range {v0 .. v5}, Landroidx/navigation/compose/t;->m(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V

    .line 40
    return-void
.end method

.method public static final q(Landroidx/navigation/i2;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/i2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public static final r(Landroidx/navigation/i2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Ljava/lang/Object;",
            "Lkotlin/reflect/KClass<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/i2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/i2;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2, p3}, Landroidx/navigation/i2;-><init>(Landroidx/navigation/u3;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;)V

    .line 10
    invoke-interface {p10, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/navigation/i2;->s()Landroidx/navigation/g2;

    .line 16
    move-result-object p1

    .line 17
    check-cast p4, Ljava/lang/Iterable;

    .line 19
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object p3

    .line 33
    check-cast p3, Landroidx/navigation/q1;

    .line 35
    invoke-virtual {p1, p3}, Landroidx/navigation/a2;->e(Landroidx/navigation/q1;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    instance-of p2, p1, Landroidx/navigation/compose/d$a;

    .line 41
    if-eqz p2, :cond_1

    .line 43
    move-object p2, p1

    .line 44
    check-cast p2, Landroidx/navigation/compose/d$a;

    .line 46
    invoke-virtual {p2, p5}, Landroidx/navigation/compose/d$a;->n1(Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-virtual {p2, p6}, Landroidx/navigation/compose/d$a;->o1(Lkotlin/jvm/functions/Function1;)V

    .line 52
    invoke-virtual {p2, p7}, Landroidx/navigation/compose/d$a;->p1(Lkotlin/jvm/functions/Function1;)V

    .line 55
    invoke-virtual {p2, p8}, Landroidx/navigation/compose/d$a;->q1(Lkotlin/jvm/functions/Function1;)V

    .line 58
    invoke-virtual {p2, p9}, Landroidx/navigation/compose/d$a;->r1(Lkotlin/jvm/functions/Function1;)V

    .line 61
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/navigation/i2;->r(Landroidx/navigation/a2;)V

    .line 64
    return-void
.end method

.method public static final synthetic s(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 11
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of navigation builder that supports AnimatedContent"
    .end annotation

    .prologue
    .line 1
    const/4 v8, 0x0

    .line 2
    const/4 v9, 0x0

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v7, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object/from16 v10, p5

    .line 13
    invoke-static/range {v0 .. v10}, Landroidx/navigation/compose/t;->u(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 16
    return-void
.end method

.method public static final synthetic t(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 11
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Deprecated in favor of navigation builder that supports sizeTransform"
    .end annotation

    .prologue
    .line 1
    const/4 v9, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object/from16 v5, p5

    .line 9
    move-object/from16 v6, p6

    .line 11
    move-object/from16 v7, p7

    .line 13
    move-object/from16 v8, p8

    .line 15
    move-object/from16 v10, p9

    .line 17
    invoke-static/range {v0 .. v10}, Landroidx/navigation/compose/t;->u(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 20
    return-void
.end method

.method public static final u(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/i2;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/navigation/c0;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/i2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/i2;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2}, Landroidx/navigation/i2;-><init>(Landroidx/navigation/u3;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-interface {p10, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/navigation/i2;->s()Landroidx/navigation/g2;

    .line 16
    move-result-object p1

    .line 17
    check-cast p3, Ljava/lang/Iterable;

    .line 19
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object p3

    .line 33
    check-cast p3, Landroidx/navigation/c0;

    .line 35
    invoke-virtual {p3}, Landroidx/navigation/c0;->a()Ljava/lang/String;

    .line 38
    move-result-object p10

    .line 39
    invoke-virtual {p3}, Landroidx/navigation/c0;->b()Landroidx/navigation/k0;

    .line 42
    move-result-object p3

    .line 43
    invoke-virtual {p1, p10, p3}, Landroidx/navigation/a2;->c(Ljava/lang/String;Landroidx/navigation/k0;)V

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    check-cast p4, Ljava/lang/Iterable;

    .line 49
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 52
    move-result-object p2

    .line 53
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 56
    move-result p3

    .line 57
    if-eqz p3, :cond_1

    .line 59
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    check-cast p3, Landroidx/navigation/q1;

    .line 65
    invoke-virtual {p1, p3}, Landroidx/navigation/a2;->e(Landroidx/navigation/q1;)V

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    instance-of p2, p1, Landroidx/navigation/compose/d$a;

    .line 71
    if-eqz p2, :cond_2

    .line 73
    move-object p2, p1

    .line 74
    check-cast p2, Landroidx/navigation/compose/d$a;

    .line 76
    invoke-virtual {p2, p5}, Landroidx/navigation/compose/d$a;->n1(Lkotlin/jvm/functions/Function1;)V

    .line 79
    invoke-virtual {p2, p6}, Landroidx/navigation/compose/d$a;->o1(Lkotlin/jvm/functions/Function1;)V

    .line 82
    invoke-virtual {p2, p7}, Landroidx/navigation/compose/d$a;->p1(Lkotlin/jvm/functions/Function1;)V

    .line 85
    invoke-virtual {p2, p8}, Landroidx/navigation/compose/d$a;->q1(Lkotlin/jvm/functions/Function1;)V

    .line 88
    invoke-virtual {p2, p9}, Landroidx/navigation/compose/d$a;->r1(Lkotlin/jvm/functions/Function1;)V

    .line 91
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/navigation/i2;->r(Landroidx/navigation/a2;)V

    .line 94
    return-void
.end method

.method public static final v(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/i2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 4
    const/4 p0, 0x0

    .line 5
    throw p0
.end method

.method public static final w(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p0    # Landroidx/navigation/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/reflect/KClass;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/navigation/i2;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Lkotlin/reflect/KClass<",
            "TT;>;",
            "Ljava/util/Map<",
            "Lkotlin/reflect/KType;",
            "Landroidx/navigation/g3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/navigation/q1;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/n0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/p0;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/m<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/compose/animation/l2;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/navigation/i2;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/i2;

    .line 3
    invoke-virtual {p0}, Landroidx/navigation/i2;->v()Landroidx/navigation/u3;

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1, p1, p2, p3}, Landroidx/navigation/i2;-><init>(Landroidx/navigation/u3;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;)V

    .line 10
    invoke-interface {p10, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-virtual {v0}, Landroidx/navigation/i2;->s()Landroidx/navigation/g2;

    .line 16
    move-result-object p1

    .line 17
    check-cast p4, Ljava/lang/Iterable;

    .line 19
    invoke-interface {p4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result p3

    .line 27
    if-eqz p3, :cond_0

    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object p3

    .line 33
    check-cast p3, Landroidx/navigation/q1;

    .line 35
    invoke-virtual {p1, p3}, Landroidx/navigation/a2;->e(Landroidx/navigation/q1;)V

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    instance-of p2, p1, Landroidx/navigation/compose/d$a;

    .line 41
    if-eqz p2, :cond_1

    .line 43
    move-object p2, p1

    .line 44
    check-cast p2, Landroidx/navigation/compose/d$a;

    .line 46
    invoke-virtual {p2, p5}, Landroidx/navigation/compose/d$a;->n1(Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-virtual {p2, p6}, Landroidx/navigation/compose/d$a;->o1(Lkotlin/jvm/functions/Function1;)V

    .line 52
    invoke-virtual {p2, p7}, Landroidx/navigation/compose/d$a;->p1(Lkotlin/jvm/functions/Function1;)V

    .line 55
    invoke-virtual {p2, p8}, Landroidx/navigation/compose/d$a;->q1(Lkotlin/jvm/functions/Function1;)V

    .line 58
    invoke-virtual {p2, p9}, Landroidx/navigation/compose/d$a;->r1(Lkotlin/jvm/functions/Function1;)V

    .line 61
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/navigation/i2;->r(Landroidx/navigation/a2;)V

    .line 64
    return-void
.end method

.method public static x(Landroidx/navigation/i2;Ljava/lang/Object;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p0, p10, 0x2

    .line 3
    if-eqz p0, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    :cond_0
    and-int/lit8 p0, p10, 0x4

    .line 10
    if-eqz p0, :cond_1

    .line 12
    sget-object p0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    invoke-static {}, Lkotlin/jvm/internal/Intrinsics;->P()V

    .line 17
    const/4 p0, 0x0

    .line 18
    throw p0
.end method

.method public static y(Landroidx/navigation/i2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 10
    move-result-object v1

    .line 11
    move-object v5, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object/from16 v5, p3

    .line 15
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 17
    if-eqz v1, :cond_1

    .line 19
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 21
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object/from16 v6, p4

    .line 25
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_2

    .line 30
    move-object v7, v2

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    move-object/from16 v7, p5

    .line 34
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 36
    if-eqz v1, :cond_3

    .line 38
    move-object v8, v2

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    move-object/from16 v8, p6

    .line 42
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 44
    if-eqz v1, :cond_4

    .line 46
    move-object v9, v7

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-object/from16 v9, p7

    .line 50
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 52
    if-eqz v1, :cond_5

    .line 54
    move-object v10, v8

    .line 55
    goto :goto_5

    .line 56
    :cond_5
    move-object/from16 v10, p8

    .line 58
    :goto_5
    and-int/lit16 v0, v0, 0x100

    .line 60
    if-eqz v0, :cond_6

    .line 62
    move-object v11, v2

    .line 63
    move-object v3, p1

    .line 64
    move-object v4, p2

    .line 65
    move-object/from16 v12, p10

    .line 67
    move-object v2, p0

    .line 68
    goto :goto_6

    .line 69
    :cond_6
    move-object/from16 v11, p9

    .line 71
    move-object v2, p0

    .line 72
    move-object v3, p1

    .line 73
    move-object v4, p2

    .line 74
    move-object/from16 v12, p10

    .line 76
    :goto_6
    invoke-static/range {v2 .. v12}, Landroidx/navigation/compose/t;->r(Landroidx/navigation/i2;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    .line 79
    return-void
.end method

.method public static z(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    move-object v3, p3

    .line 8
    and-int/lit8 p3, p6, 0x8

    .line 10
    if-eqz p3, :cond_1

    .line 12
    sget-object p4, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 14
    :cond_1
    move-object v0, p0

    .line 15
    move-object v1, p1

    .line 16
    move-object v2, p2

    .line 17
    move-object v4, p4

    .line 18
    move-object v5, p5

    .line 19
    invoke-static/range {v0 .. v5}, Landroidx/navigation/compose/t;->s(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    .line 22
    return-void
.end method
