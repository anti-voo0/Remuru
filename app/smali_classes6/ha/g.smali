.class public final Lha/g;
.super Ljava/lang/Object;
.source "KidSendTdHelper.kt"

# interfaces
.implements Lcom/sand/airdroidkid/common/im/e3;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lha/g$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lha/g;",
        "Lcom/sand/airdroidkid/common/im/e3;",
        "Lcom/sand/airdroidkids/components/ga/category/a;",
        "gaEvent",
        "<init>",
        "(Lcom/sand/airdroidkids/components/ga/category/a;)V",
        "Lcom/sand/airdroidkid/common/im/n3;",
        "category",
        "",
        "label",
        "",
        "b",
        "(Lcom/sand/airdroidkid/common/im/n3;Ljava/lang/String;)V",
        "a",
        "Lcom/sand/airdroidkids/components/ga/category/a;",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkids/components/ga/category/a;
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

.method public constructor <init>(Lcom/sand/airdroidkids/components/ga/category/a;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkids/components/ga/category/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "gaEvent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lha/g;->a:Lcom/sand/airdroidkids/components/ga/category/a;

    .line 11
    return-void
.end method


# virtual methods
.method public b(Lcom/sand/airdroidkid/common/im/n3;Ljava/lang/String;)V
    .locals 2
    .param p1    # Lcom/sand/airdroidkid/common/im/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "category"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "label"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lha/g$a;->a:[I

    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    move-result p1

    .line 17
    aget p1, v0, p1

    .line 19
    packed-switch p1, :pswitch_data_0

    .line 22
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 24
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 27
    throw p1

    .line 28
    :pswitch_0
    const p1, 0x43c98af

    .line 31
    goto :goto_0

    .line 32
    :pswitch_1
    const p1, 0x43c98ae

    .line 35
    goto :goto_0

    .line 36
    :pswitch_2
    const p1, 0x43c98ad

    .line 39
    goto :goto_0

    .line 40
    :pswitch_3
    const p1, 0x43c98ac

    .line 43
    goto :goto_0

    .line 44
    :pswitch_4
    const p1, 0x43c98ab

    .line 47
    goto :goto_0

    .line 48
    :pswitch_5
    const p1, 0x43c98aa

    .line 51
    goto :goto_0

    .line 52
    :pswitch_6
    const p1, 0x43c98a9

    .line 55
    goto :goto_0

    .line 56
    :pswitch_7
    const p1, 0x43c98a8

    .line 59
    goto :goto_0

    .line 60
    :pswitch_8
    const p1, 0x43c98a7

    .line 63
    goto :goto_0

    .line 64
    :pswitch_9
    const p1, 0x43c98a6

    .line 67
    goto :goto_0

    .line 68
    :pswitch_a
    const p1, 0x43c98a5

    .line 71
    :goto_0
    iget-object v0, p0, Lha/g;->a:Lcom/sand/airdroidkids/components/ga/category/a;

    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-virtual {v0, p1, p2, v1}, Lcom/sand/airdroidkids/components/ga/category/a;->a(ILjava/lang/String;Z)V

    .line 77
    return-void

    .line 19
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
