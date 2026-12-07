.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;
.super Ljava/lang/Object;
.source "BooleanSupplier.java"


# static fields
.field public static final FALSE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;

.field public static final TRUE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;->FALSE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier$2;

    .line 10
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier$2;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;->TRUE_SUPPLIER:Lcom/hivemq/client/internal/shaded/io/netty/util/BooleanSupplier;

    .line 15
    return-void
.end method


# virtual methods
.method public abstract get()Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
