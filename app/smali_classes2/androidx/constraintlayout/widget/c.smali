.class public Landroidx/constraintlayout/widget/c;
.super Ljava/lang/Object;
.source "ConstraintLayoutStatistics.java"


# static fields
.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field public static final g:I = 0x5

.field public static final h:I = 0x6

.field public static final i:I = 0x7

.field public static final j:I = 0x8

.field public static final k:I = 0x9

.field public static final l:I = 0xa

.field private static m:I = 0x19

.field private static final n:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/constraintlayout/core/f;

.field b:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    const/16 v1, 0x19

    .line 5
    new-array v1, v1, [C

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 10
    const/4 v1, 0x0

    .line 11
    const/16 v2, 0x20

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Landroidx/constraintlayout/widget/c;->n:Ljava/lang/String;

    .line 19
    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Landroidx/constraintlayout/core/f;

    invoke-direct {v0}, Landroidx/constraintlayout/core/f;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/c;->a(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    return-void
.end method

.method public constructor <init>(Landroidx/constraintlayout/widget/c;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Landroidx/constraintlayout/core/f;

    invoke-direct {v0}, Landroidx/constraintlayout/core/f;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 6
    iget-object p1, p1, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/f;->a(Landroidx/constraintlayout/core/f;)V

    return-void
.end method

.method private c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, " -> "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/c;->g(I)Ljava/lang/String;

    .line 32
    move-result-object p2

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    sget-object v1, Landroidx/constraintlayout/widget/c;->n:Ljava/lang/String;

    .line 40
    invoke-static {v0, v1, p2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 47
    move-result v0

    .line 48
    sget v1, Landroidx/constraintlayout/widget/c;->m:I

    .line 50
    sub-int/2addr v0, v1

    .line 51
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 54
    move-result-object p2

    .line 55
    const-string v0, " = "

    .line 57
    invoke-static {p2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 60
    move-result-object p2

    .line 61
    const-string v0, "CL Perf: "

    .line 63
    invoke-static {v0, p2, p1}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    return-object p1
.end method

.method private d(Ljava/text/DecimalFormat;Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0, p3}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 4
    move-result-wide v0

    .line 5
    long-to-float v0, v0

    .line 6
    const v1, 0x358637bd    # 1.0E-6f

    .line 9
    mul-float/2addr v0, v1

    .line 10
    const/4 v2, 0x7

    .line 11
    invoke-direct {p0, p1, v0, v2}, Landroidx/constraintlayout/widget/c;->f(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    const-string v3, " -> "

    .line 17
    invoke-static {v0, v3}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 24
    move-result-wide v3

    .line 25
    long-to-float p2, v3

    .line 26
    mul-float/2addr p2, v1

    .line 27
    invoke-direct {p0, p1, p2, v2}, Landroidx/constraintlayout/widget/c;->f(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    const-string p2, "ms"

    .line 33
    invoke-static {v0, p1, p2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p3}, Landroidx/constraintlayout/widget/c;->g(I)Ljava/lang/String;

    .line 40
    move-result-object p2

    .line 41
    new-instance p3, Ljava/lang/StringBuilder;

    .line 43
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    sget-object v0, Landroidx/constraintlayout/widget/c;->n:Ljava/lang/String;

    .line 48
    invoke-static {p3, v0, p2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 55
    move-result p3

    .line 56
    sget v0, Landroidx/constraintlayout/widget/c;->m:I

    .line 58
    sub-int/2addr p3, v0

    .line 59
    invoke-virtual {p2, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 62
    move-result-object p2

    .line 63
    const-string p3, " = "

    .line 65
    invoke-static {p2, p3}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object p2

    .line 69
    const-string p3, "CL Perf: "

    .line 71
    invoke-static {p3, p2, p1}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method private f(Ljava/text/DecimalFormat;FI)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    new-array v1, p3, [C

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>([C)V

    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x20

    .line 11
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    move-result-object v0

    .line 19
    float-to-double v1, p2

    .line 20
    invoke-virtual {p1, v1, v2}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 34
    move-result p2

    .line 35
    sub-int/2addr p2, p3

    .line 36
    invoke-virtual {p1, p2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method private i(I)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/widget/c;->g(I)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    sget-object v2, Landroidx/constraintlayout/widget/c;->n:Ljava/lang/String;

    .line 20
    invoke-static {v1, v2, p1}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 27
    move-result v1

    .line 28
    sget v2, Landroidx/constraintlayout/widget/c;->m:I

    .line 30
    sub-int/2addr v1, v2

    .line 31
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 34
    move-result-object p1

    .line 35
    const-string v1, " = "

    .line 37
    invoke-static {p1, v1}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    const-string v1, "CL Perf: "

    .line 43
    invoke-static {v1, p1, v0}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method private j(Ljava/text/DecimalFormat;I)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/c;->h(I)J

    .line 4
    move-result-wide v0

    .line 5
    long-to-float v0, v0

    .line 6
    const v1, 0x358637bd    # 1.0E-6f

    .line 9
    mul-float/2addr v0, v1

    .line 10
    const/4 v1, 0x7

    .line 11
    invoke-direct {p0, p1, v0, v1}, Landroidx/constraintlayout/widget/c;->f(Ljava/text/DecimalFormat;FI)Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/widget/c;->g(I)Ljava/lang/String;

    .line 18
    move-result-object p2

    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    sget-object v1, Landroidx/constraintlayout/widget/c;->n:Ljava/lang/String;

    .line 26
    invoke-static {v0, v1, p2}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 33
    move-result v0

    .line 34
    sget v1, Landroidx/constraintlayout/widget/c;->m:I

    .line 36
    sub-int/2addr v0, v1

    .line 37
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 40
    move-result-object p2

    .line 41
    const-string v0, " = "

    .line 43
    invoke-static {p2, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 46
    move-result-object p2

    .line 47
    const-string v0, "CL Perf: "

    .line 49
    invoke-static {v0, p2, p1}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    move-result-object p1

    .line 53
    return-object p1
.end method

.method private k(Ljava/lang/String;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/Throwable;

    .line 3
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 9
    move-result-object p1

    .line 10
    const/4 v0, 0x2

    .line 11
    aget-object p1, p1, v0

    .line 13
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 16
    invoke-virtual {p1}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 19
    new-instance p1, Ljava/text/DecimalFormat;

    .line 21
    const-string v1, "###.000"

    .line 23
    invoke-direct {p1, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 26
    const/4 v1, 0x5

    .line 27
    invoke-direct {p0, p1, v1}, Landroidx/constraintlayout/widget/c;->j(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 30
    const/4 v1, 0x7

    .line 31
    invoke-direct {p0, p1, v1}, Landroidx/constraintlayout/widget/c;->j(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 34
    const/4 v1, 0x6

    .line 35
    invoke-direct {p0, p1, v1}, Landroidx/constraintlayout/widget/c;->j(Ljava/text/DecimalFormat;I)Ljava/lang/String;

    .line 38
    const/4 p1, 0x1

    .line 39
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 42
    invoke-direct {p0, v0}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 45
    const/4 p1, 0x3

    .line 46
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 49
    const/4 p1, 0x4

    .line 50
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 53
    const/16 p1, 0x8

    .line 55
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 58
    const/16 p1, 0x9

    .line 60
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 63
    const/16 p1, 0xa

    .line 65
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->i(I)Ljava/lang/String;

    .line 68
    return-void
.end method


# virtual methods
.method public a(Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Landroidx/constraintlayout/core/f;)V

    .line 6
    iput-object p1, p0, Landroidx/constraintlayout/widget/c;->b:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    return-void
.end method

.method public b()Landroidx/constraintlayout/widget/c;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/widget/c;

    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/widget/c;-><init>(Landroidx/constraintlayout/widget/c;)V

    .line 6
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/widget/c;->b()Landroidx/constraintlayout/widget/c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->b:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;->l(Landroidx/constraintlayout/core/f;)V

    .line 9
    :cond_0
    return-void
.end method

.method g(I)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    const-string p1, ""

    .line 6
    return-object p1

    .line 7
    :pswitch_0
    const-string p1, "SimpleEquations"

    .line 9
    return-object p1

    .line 10
    :pswitch_1
    const-string p1, "SolverEquations"

    .line 12
    return-object p1

    .line 13
    :pswitch_2
    const-string p1, "SolverVariables"

    .line 15
    return-object p1

    .line 16
    :pswitch_3
    const-string p1, "MeasuresLayoutDuration"

    .line 18
    return-object p1

    .line 19
    :pswitch_4
    const-string p1, "MeasureDuration"

    .line 21
    return-object p1

    .line 22
    :pswitch_5
    const-string p1, "MeasuresWidgetsDuration "

    .line 24
    return-object p1

    .line 25
    :pswitch_6
    const-string p1, "ChildrenMeasures"

    .line 27
    return-object p1

    .line 28
    :pswitch_7
    const-string p1, "ChildCount"

    .line 30
    return-object p1

    .line 31
    :pswitch_8
    const-string p1, "MeasureCalls"

    .line 33
    return-object p1

    .line 34
    :pswitch_9
    const-string p1, "NumberOfLayouts"

    .line 36
    return-object p1

    .line 1
    :pswitch_data_0
    .packed-switch 0x1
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

.method public h(I)J
    .locals 2

    .prologue
    .line 1
    packed-switch p1, :pswitch_data_0

    .line 4
    const-wide/16 v0, 0x0

    .line 6
    return-wide v0

    .line 7
    :pswitch_0
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 9
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->U:J

    .line 11
    return-wide v0

    .line 12
    :pswitch_1
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 14
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->S:J

    .line 16
    return-wide v0

    .line 17
    :pswitch_2
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 19
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->T:J

    .line 21
    return-wide v0

    .line 22
    :pswitch_3
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 24
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->b:J

    .line 26
    return-wide v0

    .line 27
    :pswitch_4
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 29
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->O:J

    .line 31
    return-wide v0

    .line 32
    :pswitch_5
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 34
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->a:J

    .line 36
    return-wide v0

    .line 37
    :pswitch_6
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 39
    iget p1, p1, Landroidx/constraintlayout/core/f;->N:I

    .line 41
    int-to-long v0, p1

    .line 42
    return-wide v0

    .line 43
    :pswitch_7
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 45
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->P:J

    .line 47
    return-wide v0

    .line 48
    :pswitch_8
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 50
    iget-wide v0, p1, Landroidx/constraintlayout/core/f;->Q:J

    .line 52
    return-wide v0

    .line 53
    :pswitch_9
    iget-object p1, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 55
    iget p1, p1, Landroidx/constraintlayout/core/f;->M:I

    .line 57
    int-to-long v0, p1

    .line 58
    return-wide v0

    .line 1
    :pswitch_data_0
    .packed-switch 0x1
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

.method public l(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->k(Ljava/lang/String;)V

    .line 4
    return-void
.end method

.method public m(Ljava/lang/String;Landroidx/constraintlayout/widget/c;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LogConditional"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    invoke-direct {p0, p1}, Landroidx/constraintlayout/widget/c;->k(Ljava/lang/String;)V

    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/text/DecimalFormat;

    .line 9
    const-string v0, "###.000"

    .line 11
    invoke-direct {p1, v0}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 14
    new-instance v0, Ljava/lang/Throwable;

    .line 16
    invoke-direct {v0}, Ljava/lang/Throwable;-><init>()V

    .line 19
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x1

    .line 24
    aget-object v0, v0, v1

    .line 26
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 29
    invoke-virtual {v0}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 32
    const/4 v0, 0x5

    .line 33
    invoke-direct {p0, p1, p2, v0}, Landroidx/constraintlayout/widget/c;->d(Ljava/text/DecimalFormat;Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 36
    const/4 v0, 0x7

    .line 37
    invoke-direct {p0, p1, p2, v0}, Landroidx/constraintlayout/widget/c;->d(Ljava/text/DecimalFormat;Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 40
    const/4 v0, 0x6

    .line 41
    invoke-direct {p0, p1, p2, v0}, Landroidx/constraintlayout/widget/c;->d(Ljava/text/DecimalFormat;Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 44
    invoke-direct {p0, p2, v1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 47
    const/4 p1, 0x2

    .line 48
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 51
    const/4 p1, 0x3

    .line 52
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 55
    const/4 p1, 0x4

    .line 56
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 59
    const/16 p1, 0x8

    .line 61
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 64
    const/16 p1, 0x9

    .line 66
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 69
    const/16 p1, 0xa

    .line 71
    invoke-direct {p0, p2, p1}, Landroidx/constraintlayout/widget/c;->c(Landroidx/constraintlayout/widget/c;I)Ljava/lang/String;

    .line 74
    return-void
.end method

.method public n()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/widget/c;->a:Landroidx/constraintlayout/core/f;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/f;->b()V

    .line 6
    return-void
.end method
