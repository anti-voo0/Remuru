.class public final Landroidx/compose/ui/text/f$b;
.super Ljava/lang/Object;
.source "AnnotatedString.kt"

# interfaces
.implements Ljava/lang/Appendable;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/text/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/f$b$a;,
        Landroidx/compose/ui/text/f$b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1622:1\n35#2,5:1623\n35#2,5:1628\n151#2,2:1645\n35#2,5:1647\n153#2:1652\n530#2,2:1653\n35#2,3:1655\n532#2:1658\n151#2,2:1659\n35#2,5:1661\n153#2:1666\n533#2,2:1667\n39#2:1669\n535#2:1670\n81#3,4:1633\n81#3,4:1637\n81#3,4:1641\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n*L\n544#1:1623,5\n563#1:1628,5\n1003#1:1645,2\n1003#1:1647,5\n1003#1:1652\n1020#1:1653,2\n1020#1:1655,3\n1020#1:1658\n1021#1:1659,2\n1021#1:1661,5\n1021#1:1666\n1020#1:1667,2\n1020#1:1669\n1020#1:1670\n833#1:1633,4\n974#1:1637,4\n991#1:1641,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000c\n\u0002\u0008\u0003\n\u0002\u0010\r\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002?;B\u0011\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\tB\u0011\u0008\u0016\u0012\u0006\u0010\u0008\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0005\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\r\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00002\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u0017\u001a\u00020\u00002\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001b\u0010\u000bJ%\u0010\u001c\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008 \u0010!J%\u0010#\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008#\u0010$J-\u0010\'\u001a\u00020\u000c2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\'\u0010(J%\u0010+\u001a\u00020\u000c2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008+\u0010,J\'\u0010/\u001a\u00020\u000c2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008/\u00100J%\u00103\u001a\u00020\u000c2\u0006\u00102\u001a\u0002012\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u00083\u00104J%\u00107\u001a\u00020\u000c2\u0006\u00106\u001a\u0002052\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u00087\u00108J%\u0010;\u001a\u00020\u000c2\u0006\u0010:\u001a\u0002092\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008;\u0010<J-\u0010?\u001a\u00020\u000c2\u0006\u0010:\u001a\u0002092\u0006\u0010>\u001a\u00020=2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\u0004\u0008?\u0010@J\u0015\u0010A\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008A\u0010BJ\u0015\u0010C\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\"\u00a2\u0006\u0004\u0008C\u0010DJ\u0015\u0010E\u001a\u00020\u00032\u0006\u0010:\u001a\u000209\u00a2\u0006\u0004\u0008E\u0010FJD\u0010M\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010H*\u00020G2\u0008\u0008\u0002\u0010>\u001a\u00020=2\u0008\u0008\u0002\u0010:\u001a\u0002092\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00028\u00000I\u00a2\u0006\u0002\u0008K\u00a2\u0006\u0004\u0008M\u0010NJ@\u0010O\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010H*\u00020G*\u00020J2\n\u0008\u0002\u0010:\u001a\u0004\u0018\u0001092\u0017\u0010L\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000I\u00a2\u0006\u0002\u0008K\u00a2\u0006\u0004\u0008O\u0010PJ\u001d\u0010Q\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007\u00a2\u0006\u0004\u0008Q\u0010RJ\u0015\u0010S\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)\u00a2\u0006\u0004\u0008S\u0010TJ\u0017\u0010U\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-H\u0007\u00a2\u0006\u0004\u0008U\u0010VJ\u0015\u0010Y\u001a\u00020\u00032\u0006\u0010X\u001a\u00020W\u00a2\u0006\u0004\u0008Y\u0010ZJ\r\u0010[\u001a\u00020\u000c\u00a2\u0006\u0004\u0008[\u0010\\J\u0015\u0010^\u001a\u00020\u000c2\u0006\u0010]\u001a\u00020\u0003\u00a2\u0006\u0004\u0008^\u0010\u0006J\r\u0010_\u001a\u00020\n\u00a2\u0006\u0004\u0008_\u0010`J3\u0010d\u001a\u00020\u000c2\"\u0010c\u001a\u001e\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020b0a\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020b0a0IH\u0000\u00a2\u0006\u0004\u0008d\u0010eJ9\u0010g\u001a\u00020\u000c2(\u0010c\u001a$\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020b0a\u0012\u0012\u0012\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020b0a0f0IH\u0000\u00a2\u0006\u0004\u0008g\u0010eR\u0018\u0010\u0008\u001a\u00060hj\u0002`i8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010jR\"\u0010n\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020G0l0k8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008?\u0010mR\"\u0010o\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0008\u0001\u0012\u00020b0l0k8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u0010mR\u0014\u0010q\u001a\u00020J8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010pR\u0011\u0010t\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\u0008r\u0010s\u00a8\u0006u"
    }
    d2 = {
        "Landroidx/compose/ui/text/f$b;",
        "Ljava/lang/Appendable;",
        "Lkotlin/text/Appendable;",
        "",
        "capacity",
        "<init>",
        "(I)V",
        "",
        "text",
        "(Ljava/lang/String;)V",
        "Landroidx/compose/ui/text/f;",
        "(Landroidx/compose/ui/text/f;)V",
        "",
        "p",
        "",
        "char",
        "m",
        "(C)V",
        "",
        "k",
        "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f$b;",
        "start",
        "end",
        "l",
        "(Ljava/lang/CharSequence;II)Landroidx/compose/ui/text/f$b;",
        "j",
        "(C)Landroidx/compose/ui/text/f$b;",
        "n",
        "o",
        "(Landroidx/compose/ui/text/f;II)V",
        "Landroidx/compose/ui/text/z3;",
        "style",
        "g",
        "(Landroidx/compose/ui/text/z3;II)V",
        "Landroidx/compose/ui/text/u0;",
        "f",
        "(Landroidx/compose/ui/text/u0;II)V",
        "tag",
        "annotation",
        "e",
        "(Ljava/lang/String;Ljava/lang/String;II)V",
        "Landroidx/compose/ui/text/x4;",
        "ttsAnnotation",
        "h",
        "(Landroidx/compose/ui/text/x4;II)V",
        "Landroidx/compose/ui/text/y4;",
        "urlAnnotation",
        "i",
        "(Landroidx/compose/ui/text/y4;II)V",
        "Landroidx/compose/ui/text/c0$b;",
        "url",
        "d",
        "(Landroidx/compose/ui/text/c0$b;II)V",
        "Landroidx/compose/ui/text/c0$a;",
        "clickable",
        "c",
        "(Landroidx/compose/ui/text/c0$a;II)V",
        "Landroidx/compose/ui/text/p;",
        "bullet",
        "a",
        "(Landroidx/compose/ui/text/p;II)V",
        "Landroidx/compose/ui/unit/a0;",
        "indentation",
        "b",
        "(Landroidx/compose/ui/text/p;JII)V",
        "z",
        "(Landroidx/compose/ui/text/z3;)I",
        "y",
        "(Landroidx/compose/ui/text/u0;)I",
        "v",
        "(Landroidx/compose/ui/text/p;)I",
        "",
        "R",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/text/f$b$a;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "D",
        "(JLandroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "F",
        "(Landroidx/compose/ui/text/f$b$a;Landroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "x",
        "(Ljava/lang/String;Ljava/lang/String;)I",
        "A",
        "(Landroidx/compose/ui/text/x4;)I",
        "B",
        "(Landroidx/compose/ui/text/y4;)I",
        "Landroidx/compose/ui/text/c0;",
        "link",
        "w",
        "(Landroidx/compose/ui/text/c0;)I",
        "t",
        "()V",
        "index",
        "u",
        "C",
        "()Landroidx/compose/ui/text/f;",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/f$a;",
        "transform",
        "s",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "q",
        "Ljava/lang/StringBuilder;",
        "Lkotlin/text/StringBuilder;",
        "Ljava/lang/StringBuilder;",
        "",
        "Landroidx/compose/ui/text/f$b$b;",
        "Ljava/util/List;",
        "styleStack",
        "annotations",
        "Landroidx/compose/ui/text/f$b$a;",
        "bulletScope",
        "r",
        "()I",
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
        "SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1622:1\n35#2,5:1623\n35#2,5:1628\n151#2,2:1645\n35#2,5:1647\n153#2:1652\n530#2,2:1653\n35#2,3:1655\n532#2:1658\n151#2,2:1659\n35#2,5:1661\n153#2:1666\n533#2,2:1667\n39#2:1669\n535#2:1670\n81#3,4:1633\n81#3,4:1637\n81#3,4:1641\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedString$Builder\n*L\n544#1:1623,5\n563#1:1628,5\n1003#1:1645,2\n1003#1:1647,5\n1003#1:1652\n1020#1:1653,2\n1020#1:1655,3\n1020#1:1658\n1021#1:1659,2\n1021#1:1661,5\n1021#1:1666\n1020#1:1667,2\n1020#1:1669\n1020#1:1670\n833#1:1633,4\n974#1:1637,4\n991#1:1641,4\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Ljava/lang/StringBuilder;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$b$b<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$b$b<",
            "+",
            "Landroidx/compose/ui/text/f$a;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/text/f$b$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/ui/text/f$b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 4
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 6
    new-instance p1, Landroidx/compose/ui/text/f$b$a;

    invoke-direct {p1, p0}, Landroidx/compose/ui/text/f$b$a;-><init>(Landroidx/compose/ui/text/f$b;)V

    iput-object p1, p0, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x10

    .line 7
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/text/f$b;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 10
    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/ui/text/f$b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/f$b;->n(Landroidx/compose/ui/text/f;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 8
    invoke-direct {p0, v2, v0, v1}, Landroidx/compose/ui/text/f$b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/f$b;->p(Ljava/lang/String;)V

    return-void
.end method

.method public static E(Landroidx/compose/ui/text/f$b;JLandroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/text/p;->h:Landroidx/compose/ui/text/p$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/text/p;->b()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 16
    if-eqz p5, :cond_1

    .line 18
    sget-object p3, Landroidx/compose/ui/text/p;->h:Landroidx/compose/ui/text/p$a;

    .line 20
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/text/p;->a()Landroidx/compose/ui/text/p;

    .line 26
    move-result-object p3

    .line 27
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/f$b;->D(JLandroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static synthetic G(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/f$b$a;Landroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/text/f$b;->F(Landroidx/compose/ui/text/f$b$a;Landroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final A(Landroidx/compose/ui/text/x4;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/x4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method public final B(Landroidx/compose/ui/text/y4;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/y4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/text/x;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use LinkAnnotation API for links instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "pushLink(, start, end)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method public final C()Landroidx/compose/ui/text/f;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 14
    move-result v3

    .line 15
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    move-object v3, v1

    .line 19
    check-cast v3, Ljava/util/Collection;

    .line 21
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 24
    move-result v3

    .line 25
    const/4 v4, 0x0

    .line 26
    :goto_0
    if-ge v4, v3, :cond_0

    .line 28
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Landroidx/compose/ui/text/f$b$b;

    .line 34
    iget-object v6, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    .line 39
    move-result v6

    .line 40
    invoke-virtual {v5, v6}, Landroidx/compose/ui/text/f$b$b;->l(I)Landroidx/compose/ui/text/f$e;

    .line 43
    move-result-object v5

    .line 44
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 47
    add-int/lit8 v4, v4, 0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    new-instance v1, Landroidx/compose/ui/text/f;

    .line 52
    invoke-direct {v1, v0, v2}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 55
    return-object v1
.end method

.method public final D(JLandroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 20
    .param p3    # Landroidx/compose/ui/text/p;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(J",
            "Landroidx/compose/ui/text/p;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f$b$a;",
            "+TR;>;)TR;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lkotlin/Pair;

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-virtual {v0}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/compose/ui/unit/a0;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/ui/unit/a0;->w()J

    .line 26
    move-result-wide v2

    .line 27
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 30
    move-result-wide v4

    .line 31
    invoke-static/range {p1 .. p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 34
    move-result-wide v6

    .line 35
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    const-string v4, "Indentation unit types of nested bullet lists must match. Current "

    .line 45
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->u(J)Ljava/lang/String;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string v4, " and previous is "

    .line 57
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-static/range {p1 .. p2}, Landroidx/compose/ui/unit/a0;->u(J)Ljava/lang/String;

    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    move-result-object v0

    .line 71
    invoke-static {v0}, Lz0/a;->g(Ljava/lang/String;)V

    .line 74
    :cond_0
    invoke-static/range {p1 .. p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 77
    move-result-wide v4

    .line 78
    sget-object v0, Landroidx/compose/ui/unit/c0;->b:Landroidx/compose/ui/unit/c0$a;

    .line 80
    invoke-static {v0, v4, v5}, Landroidx/compose/foundation/internal/d;->a(Landroidx/compose/ui/unit/c0$a;J)Z

    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_1

    .line 86
    invoke-static/range {p1 .. p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 89
    move-result v0

    .line 90
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 93
    move-result v2

    .line 94
    add-float/2addr v2, v0

    .line 95
    const-wide v3, 0x100000000L

    .line 100
    invoke-static {v3, v4, v2}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 103
    move-result-wide v2

    .line 104
    goto :goto_0

    .line 105
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    invoke-static {}, Landroidx/compose/ui/unit/c0;->a()J

    .line 111
    move-result-wide v6

    .line 112
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_2

    .line 118
    invoke-static/range {p1 .. p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 121
    move-result v0

    .line 122
    invoke-static {v2, v3}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 125
    move-result v2

    .line 126
    add-float/2addr v2, v0

    .line 127
    const-wide v3, 0x200000000L

    .line 132
    invoke-static {v3, v4, v2}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 135
    move-result-wide v2

    .line 136
    goto :goto_0

    .line 137
    :cond_2
    move-wide/from16 v2, p1

    .line 139
    :goto_0
    move-wide v5, v2

    .line 140
    goto :goto_1

    .line 141
    :cond_3
    move-wide/from16 v5, p1

    .line 143
    :goto_1
    new-instance v0, Landroidx/compose/ui/text/u0;

    .line 145
    new-instance v12, Landroidx/compose/ui/text/style/w;

    .line 147
    const/4 v9, 0x0

    .line 148
    move-wide v7, v5

    .line 149
    move-object v4, v12

    .line 150
    invoke-direct/range {v4 .. v9}, Landroidx/compose/ui/text/style/w;-><init>(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 153
    const/16 v18, 0x1f7

    .line 155
    const/16 v19, 0x0

    .line 157
    const/4 v8, 0x0

    .line 158
    const/4 v9, 0x0

    .line 159
    const-wide/16 v10, 0x0

    .line 161
    const/4 v13, 0x0

    .line 162
    const/4 v14, 0x0

    .line 163
    const/4 v15, 0x0

    .line 164
    const/16 v16, 0x0

    .line 166
    const/16 v17, 0x0

    .line 168
    move-object v7, v0

    .line 169
    invoke-direct/range {v7 .. v19}, Landroidx/compose/ui/text/u0;-><init>(IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 172
    invoke-virtual {v1, v7}, Landroidx/compose/ui/text/f$b;->y(Landroidx/compose/ui/text/u0;)I

    .line 175
    move-result v2

    .line 176
    iget-object v0, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 178
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 181
    move-result-object v0

    .line 182
    new-instance v3, Lkotlin/Pair;

    .line 184
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/a0;->c(J)Landroidx/compose/ui/unit/a0;

    .line 187
    move-result-object v4

    .line 188
    move-object/from16 v5, p3

    .line 190
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 196
    :try_start_0
    iget-object v0, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 198
    move-object/from16 v3, p4

    .line 200
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 204
    iget-object v3, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 206
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 209
    move-result-object v3

    .line 210
    check-cast v3, Ljava/util/Collection;

    .line 212
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 215
    move-result v3

    .line 216
    if-nez v3, :cond_4

    .line 218
    iget-object v3, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 220
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 223
    move-result-object v3

    .line 224
    iget-object v4, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 226
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 229
    move-result-object v4

    .line 230
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 233
    move-result v4

    .line 234
    invoke-interface {v3, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 237
    :cond_4
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 240
    return-object v0

    .line 241
    :catchall_0
    move-exception v0

    .line 242
    iget-object v3, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 244
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 247
    move-result-object v3

    .line 248
    check-cast v3, Ljava/util/Collection;

    .line 250
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 253
    move-result v3

    .line 254
    if-nez v3, :cond_5

    .line 256
    iget-object v3, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 258
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 261
    move-result-object v3

    .line 262
    iget-object v4, v1, Landroidx/compose/ui/text/f$b;->d:Landroidx/compose/ui/text/f$b$a;

    .line 264
    invoke-virtual {v4}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 267
    move-result-object v4

    .line 268
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 271
    move-result v4

    .line 272
    invoke-interface {v3, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 275
    :cond_5
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 278
    throw v0
.end method

.method public final F(Landroidx/compose/ui/text/f$b$a;Landroidx/compose/ui/text/p;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 19
    .param p1    # Landroidx/compose/ui/text/f$b$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/p;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/compose/ui/text/f$b$a;",
            "Landroidx/compose/ui/text/p;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->b()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->A3(Ljava/util/List;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lkotlin/Pair;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/compose/ui/unit/a0;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/unit/a0;->w()J

    .line 22
    move-result-wide v1

    .line 23
    :goto_0
    move-wide v4, v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    sget-object v1, Landroidx/compose/ui/text/p;->h:Landroidx/compose/ui/text/p$a;

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/text/p;->b()J

    .line 33
    move-result-wide v1

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    if-nez p2, :cond_2

    .line 37
    if-eqz v0, :cond_1

    .line 39
    invoke-virtual {v0}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroidx/compose/ui/text/p;

    .line 45
    if-nez v0, :cond_3

    .line 47
    :cond_1
    sget-object v0, Landroidx/compose/ui/text/p;->h:Landroidx/compose/ui/text/p$a;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    invoke-static {}, Landroidx/compose/ui/text/p;->a()Landroidx/compose/ui/text/p;

    .line 55
    move-result-object v0

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move-object/from16 v0, p2

    .line 59
    :cond_3
    :goto_2
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 62
    move-result-object v1

    .line 63
    new-instance v2, Landroidx/compose/ui/text/u0;

    .line 65
    new-instance v3, Landroidx/compose/ui/text/style/w;

    .line 67
    const/4 v8, 0x0

    .line 68
    move-wide v6, v4

    .line 69
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/text/style/w;-><init>(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    const/16 v17, 0x1f7

    .line 74
    const/16 v18, 0x0

    .line 76
    const/4 v7, 0x0

    .line 77
    const/4 v8, 0x0

    .line 78
    const-wide/16 v9, 0x0

    .line 80
    const/4 v12, 0x0

    .line 81
    const/4 v13, 0x0

    .line 82
    const/4 v14, 0x0

    .line 83
    const/4 v15, 0x0

    .line 84
    const/16 v16, 0x0

    .line 86
    move-object v6, v2

    .line 87
    move-object v11, v3

    .line 88
    invoke-direct/range {v6 .. v18}, Landroidx/compose/ui/text/u0;-><init>(IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    invoke-virtual {v1, v6}, Landroidx/compose/ui/text/f$b;->y(Landroidx/compose/ui/text/u0;)I

    .line 94
    move-result v1

    .line 95
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v2, v0}, Landroidx/compose/ui/text/f$b;->v(Landroidx/compose/ui/text/p;)I

    .line 102
    move-result v2

    .line 103
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 106
    move-result-object v0

    .line 107
    move-object/from16 v3, p3

    .line 109
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 113
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v3, v2}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 120
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v2, v1}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 127
    return-object v0

    .line 128
    :catchall_0
    move-exception v0

    .line 129
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3, v2}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 136
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/text/f$b$a;->a()Landroidx/compose/ui/text/f$b;

    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v2, v1}, Landroidx/compose/ui/text/f$b;->u(I)V

    .line 143
    throw v0
.end method

.method public final a(Landroidx/compose/ui/text/p;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/p;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public append(C)Ljava/lang/Appendable;
    .locals 1

    .prologue
    .line 3
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    return-object p0
.end method

.method public bridge synthetic append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/f$b;->k(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f$b;

    return-object p0
.end method

.method public bridge synthetic append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/text/f$b;->l(Ljava/lang/CharSequence;II)Landroidx/compose/ui/text/f$b;

    return-object p0
.end method

.method public final b(Landroidx/compose/ui/text/p;JII)V
    .locals 16
    .param p1    # Landroidx/compose/ui/text/p;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/compose/ui/text/u0;

    .line 5
    new-instance v2, Landroidx/compose/ui/text/style/w;

    .line 7
    const/4 v7, 0x0

    .line 8
    move-wide/from16 v5, p2

    .line 10
    move-wide/from16 v3, p2

    .line 12
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/text/style/w;-><init>(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    const/16 v12, 0x1f7

    .line 17
    const/4 v13, 0x0

    .line 18
    move-object v6, v2

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    const-wide/16 v4, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v9, 0x0

    .line 25
    const/4 v10, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    invoke-direct/range {v1 .. v13}, Landroidx/compose/ui/text/u0;-><init>(IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    iget-object v8, v0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 32
    move-object v2, v1

    .line 33
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 35
    const/16 v6, 0x8

    .line 37
    const/4 v5, 0x0

    .line 38
    move/from16 v3, p4

    .line 40
    move/from16 v4, p5

    .line 42
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 45
    invoke-interface {v8, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    iget-object v1, v0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 50
    new-instance v9, Landroidx/compose/ui/text/f$b$b;

    .line 52
    const/16 v14, 0x8

    .line 54
    const/4 v15, 0x0

    .line 55
    move-object/from16 v10, p1

    .line 57
    move/from16 v11, p4

    .line 59
    move/from16 v12, p5

    .line 61
    invoke-direct/range {v9 .. v15}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 64
    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 67
    return-void
.end method

.method public final c(Landroidx/compose/ui/text/c0$a;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/c0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public final d(Landroidx/compose/ui/text/c0$b;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/c0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;II)V
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    invoke-static {p2}, Landroidx/compose/ui/text/c4;->a(Ljava/lang/String;)Landroidx/compose/ui/text/c4;

    .line 8
    move-result-object p2

    .line 9
    invoke-direct {v1, p2, p3, p4, p1}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    return-void
.end method

.method public final f(Landroidx/compose/ui/text/u0;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public final g(Landroidx/compose/ui/text/z3;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public final h(Landroidx/compose/ui/text/x4;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/x4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public final i(Landroidx/compose/ui/text/y4;II)V
    .locals 8
    .param p1    # Landroidx/compose/ui/text/y4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/ui/text/x;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use LinkAnnotation API for links instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "addLink(, start, end)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Landroidx/compose/ui/text/f$b$b;

    .line 5
    const/16 v6, 0x8

    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    move-object v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    return-void
.end method

.method public j(C)Landroidx/compose/ui/text/f$b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 6
    return-object p0
.end method

.method public k(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/f$b;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/text/f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/text/f;

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/f$b;->n(Landroidx/compose/ui/text/f;)V

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 16
    return-object p0
.end method

.method public l(Ljava/lang/CharSequence;II)Landroidx/compose/ui/text/f$b;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/text/f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/text/f;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/ui/text/f$b;->o(Landroidx/compose/ui/text/f;II)V

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0, p1, p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 16
    return-object p0
.end method

.method public final synthetic m(C)V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replaced by the append(Char) method that returns an Appendable. This method must be kept around for binary compatibility."
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "append"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/f$b;->j(C)Landroidx/compose/ui/text/f$b;

    .line 4
    return-void
.end method

.method public final n(Landroidx/compose/ui/text/f;)V
    .locals 9
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->d()Ljava/util/List;

    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 22
    move-object v1, p1

    .line 23
    check-cast v1, Ljava/util/Collection;

    .line 25
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    :goto_0
    if-ge v2, v1, :cond_0

    .line 32
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Landroidx/compose/ui/text/f$e;

    .line 38
    iget-object v4, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 40
    new-instance v5, Landroidx/compose/ui/text/f$b$b;

    .line 42
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 45
    move-result-object v6

    .line 46
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->i()I

    .line 49
    move-result v7

    .line 50
    add-int/2addr v7, v0

    .line 51
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->g()I

    .line 54
    move-result v8

    .line 55
    add-int/2addr v8, v0

    .line 56
    invoke-virtual {v3}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 59
    move-result-object v3

    .line 60
    invoke-direct {v5, v6, v7, v8, v3}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 63
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    add-int/lit8 v2, v2, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    return-void
.end method

.method public final o(Landroidx/compose/ui/text/f;II)V
    .locals 9
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2, p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    .line 16
    const/4 v7, 0x4

    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v3, p1

    .line 20
    move v4, p2

    .line 21
    move v5, p3

    .line 22
    invoke-static/range {v3 .. v8}, Landroidx/compose/ui/text/l;->x(Landroidx/compose/ui/text/f;IILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/util/List;

    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 28
    move-object p2, p1

    .line 29
    check-cast p2, Ljava/util/Collection;

    .line 31
    invoke-interface {p2}, Ljava/util/Collection;->size()I

    .line 34
    move-result p2

    .line 35
    const/4 p3, 0x0

    .line 36
    :goto_0
    if-ge p3, p2, :cond_0

    .line 38
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroidx/compose/ui/text/f$e;

    .line 44
    iget-object v2, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 46
    new-instance v3, Landroidx/compose/ui/text/f$b$b;

    .line 48
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$e;->h()Ljava/lang/Object;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$e;->i()I

    .line 55
    move-result v5

    .line 56
    add-int/2addr v5, v0

    .line 57
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$e;->g()I

    .line 60
    move-result v6

    .line 61
    add-int/2addr v6, v0

    .line 62
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$e;->j()Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v3, v4, v5, v6, v1}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;)V

    .line 69
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    add-int/lit8 p3, p3, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    return-void
.end method

.method public final q(Lkotlin/jvm/functions/Function1;)V
    .locals 11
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
            ">;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v2

    .line 9
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Ljava/util/Collection;

    .line 15
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    if-ge v4, v2, :cond_1

    .line 23
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Landroidx/compose/ui/text/f$b$b;

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x1

    .line 31
    invoke-static {v5, v3, v7, v6}, Landroidx/compose/ui/text/f$b$b;->n(Landroidx/compose/ui/text/f$b$b;IILjava/lang/Object;)Landroidx/compose/ui/text/f$e;

    .line 34
    move-result-object v5

    .line 35
    invoke-interface {p1, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v5

    .line 39
    check-cast v5, Ljava/util/List;

    .line 41
    new-instance v6, Ljava/util/ArrayList;

    .line 43
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 46
    move-result v7

    .line 47
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    move-object v7, v5

    .line 51
    check-cast v7, Ljava/util/Collection;

    .line 53
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 56
    move-result v7

    .line 57
    move v8, v3

    .line 58
    :goto_1
    if-ge v8, v7, :cond_0

    .line 60
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    move-result-object v9

    .line 64
    check-cast v9, Landroidx/compose/ui/text/f$e;

    .line 66
    sget-object v10, Landroidx/compose/ui/text/f$b$b;->e:Landroidx/compose/ui/text/f$b$b$a;

    .line 68
    invoke-virtual {v10, v9}, Landroidx/compose/ui/text/f$b$b$a;->a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$b$b;

    .line 71
    move-result-object v9

    .line 72
    invoke-interface {v6, v9}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 75
    add-int/lit8 v8, v8, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    invoke-static {v1, v6}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 81
    add-int/lit8 v4, v4, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 86
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 89
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 91
    invoke-interface {p1, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    return-void
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final s(Lkotlin/jvm/functions/Function1;)V
    .locals 6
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
            ">;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/util/Collection;

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    iget-object v3, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 15
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Landroidx/compose/ui/text/f$b$b;

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x1

    .line 23
    invoke-static {v3, v1, v5, v4}, Landroidx/compose/ui/text/f$b$b;->n(Landroidx/compose/ui/text/f$b$b;IILjava/lang/Object;)Landroidx/compose/ui/text/f$e;

    .line 26
    move-result-object v3

    .line 27
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroidx/compose/ui/text/f$e;

    .line 33
    iget-object v4, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 35
    sget-object v5, Landroidx/compose/ui/text/f$b$b;->e:Landroidx/compose/ui/text/f$b$b$a;

    .line 37
    invoke-virtual {v5, v3}, Landroidx/compose/ui/text/f$b$b$a;->a(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$b$b;

    .line 40
    move-result-object v3

    .line 41
    invoke-interface {v4, v2, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 44
    add-int/lit8 v2, v2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 3
    check-cast v0, Ljava/util/Collection;

    .line 5
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const-string v0, "Nothing to pop."

    .line 13
    invoke-static {v0}, Lz0/a;->g(Ljava/lang/String;)V

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 21
    move-result v1

    .line 22
    add-int/lit8 v1, v1, -0x1

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/compose/ui/text/f$b$b;

    .line 30
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 35
    move-result v1

    .line 36
    invoke-virtual {v0, v1}, Landroidx/compose/ui/text/f$b$b;->k(I)V

    .line 39
    return-void
.end method

.method public final u(I)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-ge p1, v0, :cond_0

    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v2, " should be less than "

    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v2, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 33
    move-result v2

    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lz0/a;->g(Ljava/lang/String;)V

    .line 44
    :cond_1
    :goto_1
    iget-object v0, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 46
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 49
    move-result v0

    .line 50
    sub-int/2addr v0, v1

    .line 51
    if-lt v0, p1, :cond_2

    .line 53
    invoke-virtual {p0}, Landroidx/compose/ui/text/f$b;->t()V

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    return-void
.end method

.method public final v(Landroidx/compose/ui/text/p;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/p;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method public final w(Landroidx/compose/ui/text/c0;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)I
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    invoke-static {p2}, Landroidx/compose/ui/text/c4;->a(Ljava/lang/String;)Landroidx/compose/ui/text/c4;

    .line 6
    move-result-object v1

    .line 7
    iget-object p2, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->length()I

    .line 12
    move-result v2

    .line 13
    const/4 v5, 0x4

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    move-object v4, p1

    .line 17
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 22
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 27
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 32
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 35
    move-result p1

    .line 36
    add-int/lit8 p1, p1, -0x1

    .line 38
    return p1
.end method

.method public final y(Landroidx/compose/ui/text/u0;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/u0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method

.method public final z(Landroidx/compose/ui/text/z3;)I
    .locals 7
    .param p1    # Landroidx/compose/ui/text/z3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/f$b$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/text/f$b;->a:Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->length()I

    .line 8
    move-result v2

    .line 9
    const/16 v5, 0xc

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p1

    .line 15
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/text/f$b$b;-><init>(Ljava/lang/Object;IILjava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 20
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->c:Ljava/util/List;

    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget-object p1, p0, Landroidx/compose/ui/text/f$b;->b:Ljava/util/List;

    .line 30
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 33
    move-result p1

    .line 34
    add-int/lit8 p1, p1, -0x1

    .line 36
    return p1
.end method
