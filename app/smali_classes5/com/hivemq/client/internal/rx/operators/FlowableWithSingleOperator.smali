.class abstract Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;
.super Lcom/hivemq/client/rx/FlowableWithSingle;
.source "FlowableWithSingleOperator.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<FU:",
        "Ljava/lang/Object;",
        "SU:",
        "Ljava/lang/Object;",
        "F:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/rx/FlowableWithSingle<",
        "TF;TS;>;"
    }
.end annotation


# instance fields
.field final source:Lcom/hivemq/client/rx/FlowableWithSingle;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TFU;TSU;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TFU;TSU;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/rx/FlowableWithSingle;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 6
    return-void
.end method
