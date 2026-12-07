.class public final synthetic Lu9/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lu9/c0;

.field public final synthetic c:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(ZLu9/c0;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lu9/y;->a:Z

    .line 6
    iput-object p2, p0, Lu9/y;->b:Lu9/c0;

    .line 8
    iput-object p3, p0, Lu9/y;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lu9/y;->a:Z

    .line 3
    iget-object v1, p0, Lu9/y;->b:Lu9/c0;

    .line 5
    iget-object v2, p0, Lu9/y;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    invoke-static {v0, v1, v2}, Lu9/b0;->c(ZLu9/c0;Lkotlin/jvm/functions/Function0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
