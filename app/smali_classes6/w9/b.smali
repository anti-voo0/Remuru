.class public final synthetic Lw9/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(JLkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lw9/b;->a:J

    .line 6
    iput-object p3, p0, Lw9/b;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Lw9/b;->a:J

    .line 3
    iget-object v2, p0, Lw9/b;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    invoke-static {v0, v1, v2}, Lw9/d;->b(JLkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
