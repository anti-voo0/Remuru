.class public final Landroidx/compose/ui/text/f;
.super Ljava/lang/Object;
.source "AnnotatedString.kt"

# interfaces
.implements Ljava/lang/CharSequence;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/f$a;,
        Landroidx/compose/ui/text/f$b;,
        Landroidx/compose/ui/text/f$c;,
        Landroidx/compose/ui/text/f$d;,
        Landroidx/compose/ui/text/f$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n35#2,5:1623\n251#2,2:1640\n35#2,5:1642\n253#2:1647\n103#2:1648\n35#2,5:1649\n104#2:1654\n251#2,2:1655\n35#2,5:1657\n253#2:1662\n231#2,2:1663\n35#2,5:1665\n233#2:1670\n231#2,2:1671\n35#2,5:1673\n233#2:1678\n231#2,2:1679\n35#2,5:1681\n233#2:1686\n103#2:1687\n35#2,5:1688\n104#2:1693\n1056#3:1628\n366#4:1629\n70#4:1630\n118#5,4:1631\n118#5,4:1636\n1#6:1635\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n121#1:1623,5\n221#1:1640,2\n221#1:1642,5\n221#1:1647\n231#1:1648\n231#1:1649,5\n231#1:1654\n246#1:1655,2\n246#1:1657,5\n246#1:1662\n263#1:1663,2\n263#1:1665,5\n263#1:1670\n281#1:1671,2\n281#1:1673,5\n281#1:1678\n297#1:1679,2\n297#1:1681,5\n297#1:1686\n306#1:1687\n306#1:1688,5\n306#1:1693\n137#1:1628\n148#1:1629\n151#1:1630\n153#1:1631,4\n177#1:1636,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000c\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0013\u0008\u0007\u0018\u0000 L2\u00020\u0001:\u0005L?@B\u0013B)\u0008\u0000\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB=\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0008\u0002\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u00030\u0002\u0012\u0014\u0008\u0002\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u00030\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u000eB)\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0016\u0008\u0002\u0010\u0005\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u00030\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u000fJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0087\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ1\u0010#\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u0008#\u0010$J%\u0010&\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u0008&\u0010\'J)\u0010(\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u0008(\u0010)J)\u0010+\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020*0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u0008+\u0010)J+\u0010-\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020,0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008-\u0010)J)\u0010/\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020.0\u00030\u00022\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u0008/\u0010)J\u001d\u00100\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010\u00a2\u0006\u0004\u00080\u00101J\u001a\u00103\u001a\u00020%2\u0008\u0010\u001d\u001a\u0004\u0018\u000102H\u0096\u0002\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u00087\u00108J\u0015\u00109\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u0000\u00a2\u0006\u0004\u00089\u0010:J1\u0010=\u001a\u00020\u00002\"\u0010<\u001a\u001e\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u0003\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u00030;\u00a2\u0006\u0004\u0008=\u0010>J7\u0010?\u001a\u00020\u00002(\u0010<\u001a$\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u0003\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u00030\u00020;\u00a2\u0006\u0004\u0008?\u0010>R*\u0010\u0005\u001a\u0012\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020\u00040\u0003\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008@\u0010A\u001a\u0004\u0008B\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010D\u001a\u0004\u0008E\u00108R(\u0010G\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010A\u001a\u0004\u0008F\u0010CR(\u0010I\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u0003\u0018\u00010\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008B\u0010A\u001a\u0004\u0008H\u0010CR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u00030\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010CR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u00030\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010CR\u0014\u0010M\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u00106\u00a8\u0006N"
    }
    d2 = {
        "Landroidx/compose/ui/text/f;",
        "",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "annotations",
        "",
        "text",
        "<init>",
        "(Ljava/util/List;Ljava/lang/String;)V",
        "Landroidx/compose/ui/text/z3;",
        "spanStyles",
        "Landroidx/compose/ui/text/u0;",
        "paragraphStyles",
        "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "",
        "index",
        "",
        "c",
        "(I)C",
        "startIndex",
        "endIndex",
        "u",
        "(II)Landroidx/compose/ui/text/f;",
        "Landroidx/compose/ui/text/t4;",
        "range",
        "v",
        "(J)Landroidx/compose/ui/text/f;",
        "other",
        "t",
        "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;",
        "tag",
        "start",
        "end",
        "l",
        "(Ljava/lang/String;II)Ljava/util/List;",
        "",
        "r",
        "(Ljava/lang/String;II)Z",
        "k",
        "(II)Ljava/util/List;",
        "Landroidx/compose/ui/text/x4;",
        "n",
        "Landroidx/compose/ui/text/y4;",
        "o",
        "Landroidx/compose/ui/text/c0;",
        "f",
        "q",
        "(II)Z",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "toString",
        "()Ljava/lang/String;",
        "p",
        "(Landroidx/compose/ui/text/f;)Z",
        "Lkotlin/Function1;",
        "transform",
        "s",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;",
        "b",
        "a",
        "Ljava/util/List;",
        "d",
        "()Ljava/util/List;",
        "Ljava/lang/String;",
        "m",
        "j",
        "spanStylesOrNull",
        "h",
        "paragraphStylesOrNull",
        "i",
        "g",
        "e",
        "length",
        "ui-text"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n35#2,5:1623\n251#2,2:1640\n35#2,5:1642\n253#2:1647\n103#2:1648\n35#2,5:1649\n104#2:1654\n251#2,2:1655\n35#2,5:1657\n253#2:1662\n231#2,2:1663\n35#2,5:1665\n233#2:1670\n231#2,2:1671\n35#2,5:1673\n233#2:1678\n231#2,2:1679\n35#2,5:1681\n233#2:1686\n103#2:1687\n35#2,5:1688\n104#2:1693\n1056#3:1628\n366#4:1629\n70#4:1630\n118#5,4:1631\n118#5,4:1636\n1#6:1635\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString\n*L\n121#1:1623,5\n221#1:1640,2\n221#1:1642,5\n221#1:1647\n231#1:1648\n231#1:1649,5\n231#1:1654\n246#1:1655,2\n246#1:1657,5\n246#1:1662\n263#1:1663,2\n263#1:1665,5\n263#1:1670\n281#1:1671,2\n281#1:1673,5\n281#1:1678\n297#1:1679,2\n297#1:1681,5\n297#1:1686\n306#1:1687\n306#1:1688,5\n306#1:1693\n137#1:1628\n148#1:1629\n151#1:1630\n153#1:1631,4\n177#1:1636,4\n*E\n"
    }
.end annotation


# static fields
.field public static final e:Landroidx/compose/ui/text/f$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I

.field private static final g:Landroidx/compose/runtime/saveable/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/ui/text/f;",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/u0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/text/f;->e:Landroidx/compose/ui/text/f$c;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/n3;->v1()Landroidx/compose/runtime/saveable/d0;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/ui/text/f;->g:Landroidx/compose/runtime/saveable/d0;

    .line 14
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 37
    check-cast p2, Ljava/util/Collection;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    check-cast p2, Ljava/util/List;

    invoke-direct {p0, p2, p1}, Landroidx/compose/ui/text/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 31
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 32
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V
    .locals 0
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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/u0;",
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 36
    invoke-static {p2, p3}, Landroidx/compose/ui/text/l;->i(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object p2

    invoke-direct {p0, p2, p1}, Landroidx/compose/ui/text/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 33
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 34
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 35
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/lang/String;)V
    .locals 8
    .param p1    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    iput-object p2, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    const/4 p2, 0x0

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    .line 3
    move-object v1, p1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    move v2, p2

    move-object v3, v0

    move-object v4, v3

    :goto_0
    if-ge v2, v1, :cond_5

    .line 4
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 5
    check-cast v5, Landroidx/compose/ui/text/f$e;

    .line 6
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    move-result-object v6

    instance-of v6, v6, Landroidx/compose/ui/text/z3;

    if-eqz v6, :cond_1

    if-nez v3, :cond_0

    .line 7
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 8
    :cond_0
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 9
    :cond_1
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    move-result-object v6

    instance-of v6, v6, Landroidx/compose/ui/text/u0;

    if-eqz v6, :cond_3

    if-nez v4, :cond_2

    .line 10
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 11
    :cond_2
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    move-object v3, v0

    move-object v4, v3

    .line 12
    :cond_5
    iput-object v3, p0, Landroidx/compose/ui/text/f;->c:Ljava/util/List;

    .line 13
    iput-object v4, p0, Landroidx/compose/ui/text/f;->d:Ljava/util/List;

    if-eqz v4, :cond_6

    .line 14
    check-cast v4, Ljava/lang/Iterable;

    .line 15
    new-instance p1, Landroidx/compose/ui/text/f$f;

    .line 16
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    invoke-static {v4, p1}, Lkotlin/collections/CollectionsKt;->z5(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 18
    :cond_6
    move-object p1, v0

    check-cast p1, Ljava/util/Collection;

    if-eqz p1, :cond_b

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_7

    goto :goto_5

    .line 19
    :cond_7
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/compose/ui/text/f$e;

    invoke-virtual {p1}, Landroidx/compose/ui/text/f$e;->g()I

    move-result p1

    invoke-static {p1}, Landroidx/collection/n0;->j(I)Landroidx/collection/y1;

    move-result-object p1

    .line 20
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    move v3, v2

    :goto_2
    if-ge v3, v1, :cond_b

    .line 21
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 22
    :goto_3
    iget v5, p1, Landroidx/collection/m0;->b:I

    if-eqz v5, :cond_a

    .line 23
    invoke-virtual {p1}, Landroidx/collection/m0;->V()I

    move-result v5

    .line 24
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    move-result v6

    if-lt v6, v5, :cond_8

    .line 25
    iget v5, p1, Landroidx/collection/m0;->b:I

    sub-int/2addr v5, v2

    .line 26
    invoke-virtual {p1, v5}, Landroidx/collection/y1;->s0(I)I

    goto :goto_3

    .line 27
    :cond_8
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v6

    if-gt v6, v5, :cond_9

    move v6, v2

    goto :goto_4

    :cond_9
    move v6, p2

    :goto_4
    if-nez v6, :cond_a

    .line 28
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Paragraph overlap not allowed, end "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " should be less than or equal to "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 29
    invoke-static {v5}, Lz0/a;->e(Ljava/lang/String;)V

    .line 30
    :cond_a
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    move-result v4

    invoke-virtual {p1, v4}, Landroidx/collection/y1;->b0(I)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_b
    :goto_5
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/runtime/saveable/d0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/f;->g:Landroidx/compose/runtime/saveable/d0;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final b(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;+",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;>;)",
            "Landroidx/compose/ui/text/f;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/f$b;-><init>(Landroidx/compose/ui/text/f;)V

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/f$b;->q(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b;->C()Landroidx/compose/ui/text/f;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public c(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final charAt(I)C
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->charAt(I)C

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/text/f;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 13
    check-cast p1, Landroidx/compose/ui/text/f;

    .line 15
    iget-object v3, p1, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 26
    iget-object p1, p1, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 28
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public final f(II)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/c0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_2

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    move-object v5, v4

    .line 29
    check-cast v5, Landroidx/compose/ui/text/f$e;

    .line 31
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    instance-of v6, v6, Landroidx/compose/ui/text/c0;

    .line 37
    if-eqz v6, :cond_0

    .line 39
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->i()I

    .line 42
    move-result v6

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->g()I

    .line 46
    move-result v5

    .line 47
    invoke-static {p1, p2, v6, v5}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 53
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 61
    :cond_2
    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>"

    .line 63
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    return-object v1
.end method

.method public final g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/u0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->d:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    return-object v0
.end method

.method public final h()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/u0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->d:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    add-int/2addr v0, v1

    .line 20
    return v0
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->c:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 7
    :cond_0
    return-object v0
.end method

.method public final j()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/z3;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final k(II)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_1

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 30
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    instance-of v5, v5, Landroidx/compose/ui/text/c4;

    .line 36
    if-eqz v5, :cond_0

    .line 38
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 41
    move-result v5

    .line 42
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 45
    move-result v6

    .line 46
    invoke-static {p1, p2, v5, v6}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_0

    .line 52
    invoke-static {v4}, Landroidx/compose/ui/text/d4;->a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;

    .line 55
    move-result-object v4

    .line 56
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 59
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return-object v1

    .line 63
    :cond_2
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 65
    return-object p1
.end method

.method public final l(Ljava/lang/String;II)Ljava/util/List;
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_1

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 30
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 33
    move-result-object v5

    .line 34
    instance-of v5, v5, Landroidx/compose/ui/text/c4;

    .line 36
    if-eqz v5, :cond_0

    .line 38
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 41
    move-result-object v5

    .line 42
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_0

    .line 48
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 51
    move-result v5

    .line 52
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 55
    move-result v6

    .line 56
    invoke-static {p2, p3, v5, v6}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_0

    .line 62
    invoke-static {v4}, Landroidx/compose/ui/text/d4;->a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;

    .line 65
    move-result-object v4

    .line 66
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 69
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    return-object v1

    .line 73
    :cond_2
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 75
    return-object p1
.end method

.method public final length()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final n(II)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/x4;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_2

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    move-object v5, v4

    .line 29
    check-cast v5, Landroidx/compose/ui/text/f$e;

    .line 31
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    instance-of v6, v6, Landroidx/compose/ui/text/x4;

    .line 37
    if-eqz v6, :cond_0

    .line 39
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->i()I

    .line 42
    move-result v6

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->g()I

    .line 46
    move-result v5

    .line 47
    invoke-static {p1, p2, v6, v5}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 53
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 61
    :cond_2
    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>"

    .line 63
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    return-object v1
.end method

.method public final o(II)Ljava/util/List;
    .locals 7
    .annotation build Landroidx/compose/ui/text/x;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/y4;",
            ">;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use LinkAnnotation API instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "getLinkAnnotations(start, end)"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_2

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    move-object v5, v4

    .line 29
    check-cast v5, Landroidx/compose/ui/text/f$e;

    .line 31
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    instance-of v6, v6, Landroidx/compose/ui/text/y4;

    .line 37
    if-eqz v6, :cond_0

    .line 39
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->i()I

    .line 42
    move-result v6

    .line 43
    invoke-virtual {v5}, Landroidx/compose/ui/text/f$e;->g()I

    .line 46
    move-result v5

    .line 47
    invoke-static {p1, p2, v6, v5}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 53
    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 56
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 61
    :cond_2
    const-string p1, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>"

    .line 63
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    return-object v1
.end method

.method public final p(Landroidx/compose/ui/text/f;)Z
    .locals 1
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    iget-object p1, p1, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final q(II)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    move-object v2, v0

    .line 7
    check-cast v2, Ljava/util/Collection;

    .line 9
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 12
    move-result v2

    .line 13
    move v3, v1

    .line 14
    :goto_0
    if-ge v3, v2, :cond_1

    .line 16
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 22
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 25
    move-result-object v5

    .line 26
    instance-of v5, v5, Landroidx/compose/ui/text/c0;

    .line 28
    if-eqz v5, :cond_0

    .line 30
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 33
    move-result v5

    .line 34
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 37
    move-result v4

    .line 38
    invoke-static {p1, p2, v5, v4}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_0

    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return v1
.end method

.method public final r(Ljava/lang/String;II)Z
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    move-object v2, v0

    .line 7
    check-cast v2, Ljava/util/Collection;

    .line 9
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 12
    move-result v2

    .line 13
    move v3, v1

    .line 14
    :goto_0
    if-ge v3, v2, :cond_1

    .line 16
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Landroidx/compose/ui/text/f$e;

    .line 22
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 25
    move-result-object v5

    .line 26
    instance-of v5, v5, Landroidx/compose/ui/text/c4;

    .line 28
    if-eqz v5, :cond_0

    .line 30
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 33
    move-result-object v5

    .line 34
    invoke-static {p1, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result v5

    .line 38
    if-eqz v5, :cond_0

    .line 40
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->i()I

    .line 43
    move-result v5

    .line 44
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$e;->g()I

    .line 47
    move-result v4

    .line 48
    invoke-static {p2, p3, v5, v4}, Landroidx/compose/ui/text/l;->z(IIII)Z

    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_0

    .line 54
    const/4 p1, 0x1

    .line 55
    return p1

    .line 56
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    return v1
.end method

.method public final s(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;+",
            "Landroidx/compose/ui/text/f$e<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;)",
            "Landroidx/compose/ui/text/f;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/f$b;-><init>(Landroidx/compose/ui/text/f;)V

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/f$b;->s(Lkotlin/jvm/functions/Function1;)V

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b;->C()Landroidx/compose/ui/text/f;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic subSequence(II)Ljava/lang/CharSequence;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/text/f;->u(II)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final t(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/f;
    .locals 1
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/text/f$b;-><init>(Landroidx/compose/ui/text/f;)V

    .line 6
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/f$b;->n(Landroidx/compose/ui/text/f;)V

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b;->C()Landroidx/compose/ui/text/f;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public u(II)Landroidx/compose/ui/text/f;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-gt p1, p2, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    if-nez v0, :cond_1

    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    const-string v1, "start ("

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    const-string v1, ") should be less or equal to end ("

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    const/16 v1, 0x29

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lz0/a;->e(Ljava/lang/String;)V

    .line 38
    :cond_1
    if-nez p1, :cond_2

    .line 40
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 42
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 45
    move-result v0

    .line 46
    if-ne p2, v0, :cond_2

    .line 48
    return-object p0

    .line 49
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/text/f;->b:Ljava/lang/String;

    .line 51
    invoke-virtual {v0, p1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    const-string v1, "substring(...)"

    .line 57
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    iget-object v1, p0, Landroidx/compose/ui/text/f;->a:Ljava/util/List;

    .line 62
    invoke-static {v1, p1, p2}, Landroidx/compose/ui/text/l;->j(Ljava/util/List;II)Ljava/util/List;

    .line 65
    move-result-object p1

    .line 66
    new-instance p2, Landroidx/compose/ui/text/f;

    .line 68
    invoke-direct {p2, p1, v0}, Landroidx/compose/ui/text/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 71
    return-object p2
.end method

.method public final v(J)Landroidx/compose/ui/text/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 4
    move-result v0

    .line 5
    invoke-static {p1, p2}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/compose/ui/text/f;->u(II)Landroidx/compose/ui/text/f;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
