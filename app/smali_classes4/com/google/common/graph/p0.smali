.class final Lcom/google/common/graph/p0;
.super Ljava/lang/Object;
.source "GraphConstants.java"


# annotations
.annotation runtime Lcom/google/common/graph/g0;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/graph/p0$a;
    }
.end annotation


# static fields
.field static final a:I = 0x2

.field static final b:I = 0xa

.field static final c:I = 0x14

.field static final d:F = 1.0f

.field static final e:I = 0x2

.field static final f:Ljava/lang/String;

.field static final g:Ljava/lang/String;

.field static final h:Ljava/lang/String;

.field static final i:Ljava/lang/String;

.field static final j:Ljava/lang/String;

.field static final k:Ljava/lang/String;

.field static final l:Ljava/lang/String;

.field static final m:Ljava/lang/String;

.field static final n:Ljava/lang/String;

.field static final o:Ljava/lang/String;

.field static final p:Ljava/lang/String;

.field static final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Edge %s already exists in the graph."

    sput-object v0, Lcom/google/common/graph/p0;->p:Ljava/lang/String;

    const-string v0, "Mismatch: endpoints\' ordering is not compatible with directionality of the graph"

    sput-object v0, Lcom/google/common/graph/p0;->q:Ljava/lang/String;

    const-string v0, "Node %s is not an element of this graph."

    sput-object v0, Lcom/google/common/graph/p0;->f:Ljava/lang/String;

    const-string v0, "Edge %s is not an element of this graph."

    sput-object v0, Lcom/google/common/graph/p0;->g:Ljava/lang/String;

    const-string v0, "Node %s that was used to generate this set is no longer in the graph."

    sput-object v0, Lcom/google/common/graph/p0;->h:Ljava/lang/String;

    const-string v0, "Node %s or node %s that were used to generate this set are no longer in the graph."

    sput-object v0, Lcom/google/common/graph/p0;->i:Ljava/lang/String;

    const-string v0, "Edge %s that was used to generate this set is no longer in the graph."

    sput-object v0, Lcom/google/common/graph/p0;->j:Ljava/lang/String;

    const-string v0, "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s."

    sput-object v0, Lcom/google/common/graph/p0;->k:Ljava/lang/String;

    const-string v0, "Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead."

    sput-object v0, Lcom/google/common/graph/p0;->l:Ljava/lang/String;

    const-string v0, "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder."

    sput-object v0, Lcom/google/common/graph/p0;->m:Ljava/lang/String;

    const-string v0, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder."

    sput-object v0, Lcom/google/common/graph/p0;->n:Ljava/lang/String;

    const-string v0, "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don\'t."

    sput-object v0, Lcom/google/common/graph/p0;->o:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
