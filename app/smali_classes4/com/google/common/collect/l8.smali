.class public final synthetic Lcom/google/common/collect/l8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Lcom/google/common/collect/m8$a$a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/collect/m8$a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/collect/l8;->a:Lcom/google/common/collect/m8$a$a;

    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/l8;->a:Lcom/google/common/collect/m8$a$a;

    .line 3
    invoke-static {v0, p1}, Lcom/google/common/collect/m8$a$a;->j(Lcom/google/common/collect/m8$a$a;Ljava/lang/Object;)Ljava/util/Collection;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
