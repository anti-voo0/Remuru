.class public final synthetic Landroidx/room/support/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/room/support/m;->a:J

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/room/support/m;->a:J

    .line 3
    check-cast p1, Lv3/d;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/room/support/p$a;->g(JLv3/d;)Ljava/lang/Object;

    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1
.end method
