.class public final synthetic Lkotlinx/serialization/internal/f3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlinx/serialization/internal/g3;

.field public final synthetic b:Lkotlinx/serialization/e;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/serialization/internal/g3;Lkotlinx/serialization/e;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/serialization/internal/f3;->a:Lkotlinx/serialization/internal/g3;

    .line 6
    iput-object p2, p0, Lkotlinx/serialization/internal/f3;->b:Lkotlinx/serialization/e;

    .line 8
    iput-object p3, p0, Lkotlinx/serialization/internal/f3;->c:Ljava/lang/Object;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/f3;->a:Lkotlinx/serialization/internal/g3;

    .line 3
    iget-object v1, p0, Lkotlinx/serialization/internal/f3;->b:Lkotlinx/serialization/e;

    .line 5
    iget-object v2, p0, Lkotlinx/serialization/internal/f3;->c:Ljava/lang/Object;

    .line 7
    invoke-static {v0, v1, v2}, Lkotlinx/serialization/internal/g3;->H(Lkotlinx/serialization/internal/g3;Lkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
