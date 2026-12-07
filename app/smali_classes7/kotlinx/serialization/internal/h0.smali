.class public final synthetic Lkotlinx/serialization/internal/h0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lkotlinx/serialization/internal/i0;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/String;Lkotlinx/serialization/internal/i0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lkotlinx/serialization/internal/h0;->a:I

    .line 6
    iput-object p2, p0, Lkotlinx/serialization/internal/h0;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lkotlinx/serialization/internal/h0;->c:Lkotlinx/serialization/internal/i0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lkotlinx/serialization/internal/h0;->a:I

    .line 3
    iget-object v1, p0, Lkotlinx/serialization/internal/h0;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Lkotlinx/serialization/internal/h0;->c:Lkotlinx/serialization/internal/i0;

    .line 7
    invoke-static {v0, v1, v2}, Lkotlinx/serialization/internal/i0;->z(ILjava/lang/String;Lkotlinx/serialization/internal/i0;)[Lkotlinx/serialization/descriptors/f;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
