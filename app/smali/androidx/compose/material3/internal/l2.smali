.class public final Landroidx/compose/material3/internal/l2;
.super Ljava/lang/Object;
.source "MenuPosition.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,394:1\n1#2:395\n54#3:396\n54#3:398\n54#3:400\n59#3:402\n59#3:404\n59#3:406\n85#4:397\n85#4:399\n85#4:401\n90#4:403\n90#4:405\n90#4:407\n80#4:409\n32#5:408\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n*L\n333#1:396\n345#1:398\n350#1:400\n362#1:402\n374#1:404\n379#1:406\n333#1:397\n345#1:399\n350#1:401\n362#1:403\n374#1:405\n379#1:407\n386#1:409\n386#1:408\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0081\u0008\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00128\u0008\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00020\u000e0\u0008\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J/\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ@\u0010 \u001a2\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00020\u000e0\u0008H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010!Jh\u0010\"\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u000628\u0008\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00020\u000e0\u0008H\u00c6\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0010\u0010%\u001a\u00020$H\u00d6\u0001\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008\'\u0010\u001fJ\u001a\u0010+\u001a\u00020*2\u0008\u0010)\u001a\u0004\u0018\u00010(H\u00d6\u0003\u00a2\u0006\u0004\u0008+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010-\u001a\u0004\u0008.\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00082\u00103\u001a\u0004\u00084\u0010\u001fRG\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00020\u000e0\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u00105\u001a\u0004\u00086\u0010!R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u00108R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u00108R\u0014\u0010;\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u00108R\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u00108R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0014\u0010A\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010?R\u0014\u0010B\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u0010?R\u0014\u0010C\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010?R\u0014\u0010D\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u0010?\u00a8\u0006E"
    }
    d2 = {
        "Landroidx/compose/material3/internal/l2;",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/ui/unit/k;",
        "contentOffset",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "verticalMargin",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/t;",
        "Lkotlin/ParameterName;",
        "name",
        "anchorBounds",
        "menuBounds",
        "",
        "onPositionCalculated",
        "<init>",
        "(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "d",
        "()J",
        "e",
        "()Landroidx/compose/ui/unit/e;",
        "f",
        "()I",
        "g",
        "()Lkotlin/jvm/functions/Function2;",
        "h",
        "(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)Landroidx/compose/material3/internal/l2;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "J",
        "j",
        "b",
        "Landroidx/compose/ui/unit/e;",
        "k",
        "c",
        "I",
        "m",
        "Lkotlin/jvm/functions/Function2;",
        "l",
        "Landroidx/compose/material3/internal/a3$a;",
        "Landroidx/compose/material3/internal/a3$a;",
        "startToAnchorStart",
        "endToAnchorEnd",
        "leftToWindowLeft",
        "rightToWindowRight",
        "Landroidx/compose/material3/internal/a3$b;",
        "i",
        "Landroidx/compose/material3/internal/a3$b;",
        "topToAnchorBottom",
        "bottomToAnchorTop",
        "centerToAnchorTop",
        "topToWindowTop",
        "bottomToWindowBottom",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,394:1\n1#2:395\n54#3:396\n54#3:398\n54#3:400\n59#3:402\n59#3:404\n59#3:406\n85#4:397\n85#4:399\n85#4:401\n90#4:403\n90#4:405\n90#4:407\n80#4:409\n32#5:408\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/DropdownMenuPositionProvider\n*L\n333#1:396\n345#1:398\n350#1:400\n362#1:402\n374#1:404\n379#1:406\n333#1:397\n345#1:399\n350#1:401\n362#1:403\n374#1:405\n379#1:407\n386#1:409\n386#1:408\n*E\n"
    }
.end annotation


# static fields
.field public static final n:I


# instance fields
.field private final a:J

.field private final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:I

.field private final d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/material3/internal/a3$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/material3/internal/a3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/material3/internal/a3$b;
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

.method private constructor <init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/e;",
            "I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 4
    iput-object p3, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iput p4, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 6
    iput-object p5, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/k;->j(J)F

    move-result p5

    invoke-interface {p3, p5}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result p5

    .line 8
    sget-object v0, Landroidx/compose/material3/internal/a3;->a:Landroidx/compose/material3/internal/a3;

    invoke-virtual {v0, p5}, Landroidx/compose/material3/internal/a3;->m(I)Landroidx/compose/material3/internal/a3$a;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/material3/internal/l2;->e:Landroidx/compose/material3/internal/a3$a;

    .line 9
    invoke-virtual {v0, p5}, Landroidx/compose/material3/internal/a3;->g(I)Landroidx/compose/material3/internal/a3$a;

    move-result-object p5

    iput-object p5, p0, Landroidx/compose/material3/internal/l2;->f:Landroidx/compose/material3/internal/a3$a;

    const/4 p5, 0x0

    .line 10
    invoke-virtual {v0, p5}, Landroidx/compose/material3/internal/a3;->i(I)Landroidx/compose/material3/internal/a3$a;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/material3/internal/l2;->g:Landroidx/compose/material3/internal/a3$a;

    .line 11
    invoke-virtual {v0, p5}, Landroidx/compose/material3/internal/a3;->k(I)Landroidx/compose/material3/internal/a3$a;

    move-result-object p5

    iput-object p5, p0, Landroidx/compose/material3/internal/l2;->h:Landroidx/compose/material3/internal/a3$a;

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/k;->l(J)F

    move-result p1

    invoke-interface {p3, p1}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Landroidx/compose/material3/internal/a3;->o(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/internal/l2;->i:Landroidx/compose/material3/internal/a3$b;

    .line 14
    invoke-virtual {v0, p1}, Landroidx/compose/material3/internal/a3;->a(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p2

    iput-object p2, p0, Landroidx/compose/material3/internal/l2;->j:Landroidx/compose/material3/internal/a3$b;

    .line 15
    invoke-virtual {v0, p1}, Landroidx/compose/material3/internal/a3;->e(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/l2;->k:Landroidx/compose/material3/internal/a3$b;

    .line 16
    invoke-virtual {v0, p4}, Landroidx/compose/material3/internal/a3;->q(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/l2;->l:Landroidx/compose/material3/internal/a3$b;

    .line 17
    invoke-virtual {v0, p4}, Landroidx/compose/material3/internal/a3;->c(I)Landroidx/compose/material3/internal/a3$b;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/internal/l2;->m:Landroidx/compose/material3/internal/a3$b;

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 18
    invoke-static {}, Landroidx/compose/material3/ck;->n()F

    move-result p4

    invoke-interface {p3, p4}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result p4

    :cond_0
    move v4, p4

    and-int/lit8 p4, p6, 0x8

    if-eqz p4, :cond_1

    .line 19
    new-instance p5, Landroidx/compose/material3/internal/k2;

    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    :cond_1
    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v5, p5

    .line 20
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/l2;-><init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public synthetic constructor <init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material3/internal/l2;-><init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public static b(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static i(Landroidx/compose/material3/internal/l2;JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;ILjava/lang/Object;)Landroidx/compose/material3/internal/l2;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 3
    if-eqz p7, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 7
    :cond_0
    move-wide v1, p1

    .line 8
    and-int/lit8 p1, p6, 0x2

    .line 10
    if-eqz p1, :cond_1

    .line 12
    iget-object p3, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    and-int/lit8 p1, p6, 0x4

    .line 17
    if-eqz p1, :cond_2

    .line 19
    iget p4, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 21
    :cond_2
    move v4, p4

    .line 22
    and-int/lit8 p1, p6, 0x8

    .line 24
    if-eqz p1, :cond_3

    .line 26
    iget-object p5, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 28
    :cond_3
    move-object v5, p5

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    new-instance v0, Landroidx/compose/material3/internal/l2;

    .line 34
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/l2;-><init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)V

    .line 37
    return-object v0
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 20
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v7, p5

    .line 5
    const/4 v9, 0x3

    .line 6
    const/4 v10, 0x0

    .line 7
    const/4 v11, 0x1

    .line 8
    const/4 v12, 0x2

    .line 9
    iget-object v1, v0, Landroidx/compose/material3/internal/l2;->e:Landroidx/compose/material3/internal/a3$a;

    .line 11
    iget-object v2, v0, Landroidx/compose/material3/internal/l2;->f:Landroidx/compose/material3/internal/a3$a;

    .line 13
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/unit/t;->o()J

    .line 16
    move-result-wide v3

    .line 17
    const/16 v13, 0x20

    .line 19
    shr-long/2addr v3, v13

    .line 20
    long-to-int v3, v3

    .line 21
    shr-long v4, p2, v13

    .line 23
    long-to-int v14, v4

    .line 24
    div-int/lit8 v4, v14, 0x2

    .line 26
    if-ge v3, v4, :cond_0

    .line 28
    iget-object v3, v0, Landroidx/compose/material3/internal/l2;->g:Landroidx/compose/material3/internal/a3$a;

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v3, v0, Landroidx/compose/material3/internal/l2;->h:Landroidx/compose/material3/internal/a3$a;

    .line 33
    :goto_0
    new-array v4, v9, [Landroidx/compose/material3/internal/a3$a;

    .line 35
    aput-object v1, v4, v10

    .line 37
    aput-object v2, v4, v11

    .line 39
    aput-object v3, v4, v12

    .line 41
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 44
    move-result-object v15

    .line 45
    move-object v1, v15

    .line 46
    check-cast v1, Ljava/util/Collection;

    .line 48
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 51
    move-result v1

    .line 52
    move v2, v10

    .line 53
    :goto_1
    if-ge v2, v1, :cond_2

    .line 55
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Landroidx/compose/material3/internal/a3$a;

    .line 61
    shr-long v4, v7, v13

    .line 63
    long-to-int v5, v4

    .line 64
    move-object/from16 v6, p4

    .line 66
    move/from16 v16, v1

    .line 68
    move-object v1, v3

    .line 69
    move/from16 v17, v9

    .line 71
    move-wide/from16 v3, p2

    .line 73
    move v9, v2

    .line 74
    move-object/from16 v2, p1

    .line 76
    invoke-interface/range {v1 .. v6}, Landroidx/compose/material3/internal/a3$a;->a(Landroidx/compose/ui/unit/t;JILandroidx/compose/ui/unit/x;)I

    .line 79
    move-result v1

    .line 80
    invoke-static {v15}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 83
    move-result v6

    .line 84
    if-eq v9, v6, :cond_3

    .line 86
    if-ltz v1, :cond_1

    .line 88
    add-int/2addr v5, v1

    .line 89
    if-gt v5, v14, :cond_1

    .line 91
    goto :goto_2

    .line 92
    :cond_1
    add-int/lit8 v1, v9, 0x1

    .line 94
    move v2, v1

    .line 95
    move/from16 v1, v16

    .line 97
    move/from16 v9, v17

    .line 99
    goto :goto_1

    .line 100
    :cond_2
    move-object/from16 v2, p1

    .line 102
    move-wide/from16 v3, p2

    .line 104
    move/from16 v17, v9

    .line 106
    move v1, v10

    .line 107
    :cond_3
    :goto_2
    iget-object v5, v0, Landroidx/compose/material3/internal/l2;->i:Landroidx/compose/material3/internal/a3$b;

    .line 109
    iget-object v6, v0, Landroidx/compose/material3/internal/l2;->j:Landroidx/compose/material3/internal/a3$b;

    .line 111
    iget-object v9, v0, Landroidx/compose/material3/internal/l2;->k:Landroidx/compose/material3/internal/a3$b;

    .line 113
    invoke-virtual {v2}, Landroidx/compose/ui/unit/t;->o()J

    .line 116
    move-result-wide v14

    .line 117
    const-wide v18, 0xffffffffL

    .line 122
    and-long v14, v14, v18

    .line 124
    long-to-int v14, v14

    .line 125
    move v15, v10

    .line 126
    move/from16 v16, v11

    .line 128
    and-long v10, v3, v18

    .line 130
    long-to-int v10, v10

    .line 131
    div-int/lit8 v11, v10, 0x2

    .line 133
    if-ge v14, v11, :cond_4

    .line 135
    iget-object v11, v0, Landroidx/compose/material3/internal/l2;->l:Landroidx/compose/material3/internal/a3$b;

    .line 137
    goto :goto_3

    .line 138
    :cond_4
    iget-object v11, v0, Landroidx/compose/material3/internal/l2;->m:Landroidx/compose/material3/internal/a3$b;

    .line 140
    :goto_3
    const/4 v14, 0x4

    .line 141
    new-array v14, v14, [Landroidx/compose/material3/internal/a3$b;

    .line 143
    aput-object v5, v14, v15

    .line 145
    aput-object v6, v14, v16

    .line 147
    aput-object v9, v14, v12

    .line 149
    aput-object v11, v14, v17

    .line 151
    invoke-static {v14}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 154
    move-result-object v5

    .line 155
    move-object v6, v5

    .line 156
    check-cast v6, Ljava/util/Collection;

    .line 158
    invoke-interface {v6}, Ljava/util/Collection;->size()I

    .line 161
    move-result v6

    .line 162
    move v9, v15

    .line 163
    :goto_4
    if-ge v9, v6, :cond_7

    .line 165
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    move-result-object v11

    .line 169
    check-cast v11, Landroidx/compose/material3/internal/a3$b;

    .line 171
    move v12, v13

    .line 172
    and-long v13, v7, v18

    .line 174
    long-to-int v13, v13

    .line 175
    invoke-interface {v11, v2, v3, v4, v13}, Landroidx/compose/material3/internal/a3$b;->a(Landroidx/compose/ui/unit/t;JI)I

    .line 178
    move-result v11

    .line 179
    invoke-static {v5}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 182
    move-result v14

    .line 183
    if-eq v9, v14, :cond_6

    .line 185
    iget v14, v0, Landroidx/compose/material3/internal/l2;->c:I

    .line 187
    if-lt v11, v14, :cond_5

    .line 189
    add-int/2addr v13, v11

    .line 190
    sub-int v14, v10, v14

    .line 192
    if-gt v13, v14, :cond_5

    .line 194
    goto :goto_5

    .line 195
    :cond_5
    add-int/lit8 v9, v9, 0x1

    .line 197
    move v13, v12

    .line 198
    goto :goto_4

    .line 199
    :cond_6
    :goto_5
    move v10, v11

    .line 200
    goto :goto_6

    .line 201
    :cond_7
    move v12, v13

    .line 202
    move v10, v15

    .line 203
    :goto_6
    int-to-long v3, v1

    .line 204
    shl-long/2addr v3, v12

    .line 205
    int-to-long v5, v10

    .line 206
    and-long v5, v5, v18

    .line 208
    or-long/2addr v3, v5

    .line 209
    iget-object v1, v0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 211
    invoke-static {v3, v4, v7, v8}, Landroidx/compose/ui/unit/u;->b(JJ)Landroidx/compose/ui/unit/t;

    .line 214
    move-result-object v5

    .line 215
    invoke-interface {v1, v2, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    return-wide v3
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 3
    return-wide v0
.end method

.method public final e()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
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
    instance-of v1, p1, Landroidx/compose/material3/internal/l2;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/material3/internal/l2;

    .line 13
    iget-wide v3, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 15
    iget-wide v5, p1, Landroidx/compose/material3/internal/l2;->a:J

    .line 17
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/unit/k;->h(JJ)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 26
    iget-object v3, p1, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget v1, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 37
    iget v3, p1, Landroidx/compose/material3/internal/l2;->c:I

    .line 39
    if-eq v1, v3, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 44
    iget-object p1, p1, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 46
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_5

    .line 52
    return v2

    .line 53
    :cond_5
    return v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 3
    return v0
.end method

.method public final g()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final h(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)Landroidx/compose/material3/internal/l2;
    .locals 6
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/unit/e;",
            "I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "-",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/material3/internal/l2;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/l2;

    .line 3
    move-wide v1, p1

    .line 4
    move-object v3, p3

    .line 5
    move v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/internal/l2;-><init>(JLandroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function2;)V

    .line 10
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget v0, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 20
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 23
    move-result v0

    .line 24
    iget-object v1, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 29
    move-result v1

    .line 30
    add-int/2addr v1, v0

    .line 31
    return v1
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 3
    return-wide v0
.end method

.method public final k()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final l()Lkotlin/jvm/functions/Function2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/unit/t;",
            "Landroidx/compose/ui/unit/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 3
    return-object v0
.end method

.method public final m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "DropdownMenuPositionProvider(contentOffset="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/compose/material3/internal/l2;->a:J

    .line 10
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/k;->q(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", density="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-object v1, p0, Landroidx/compose/material3/internal/l2;->b:Landroidx/compose/ui/unit/e;

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", verticalMargin="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget v1, p0, Landroidx/compose/material3/internal/l2;->c:I

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    const-string v1, ", onPositionCalculated="

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget-object v1, p0, Landroidx/compose/material3/internal/l2;->d:Lkotlin/jvm/functions/Function2;

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const/16 v1, 0x29

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method
