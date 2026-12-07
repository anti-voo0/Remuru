.class public final Lcom/google/zxing/client/result/i;
.super Lcom/google/zxing/client/result/u;
.source "EmailAddressResultParser.java"


# static fields
.field private static final g:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, ","

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/zxing/client/result/i;->g:Ljava/util/regex/Pattern;

    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic k(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/q;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/google/zxing/client/result/i;->q(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/h;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public q(Lcom/google/zxing/n;)Lcom/google/zxing/client/result/h;
    .locals 10

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/zxing/client/result/u;->c(Lcom/google/zxing/n;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "mailto:"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_2

    .line 14
    const-string v0, "MAILTO:"

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {p1}, Lcom/google/zxing/client/result/j;->s(Ljava/lang/String;)Z

    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    return-object v1

    .line 30
    :cond_1
    new-instance v0, Lcom/google/zxing/client/result/h;

    .line 32
    invoke-direct {v0, p1}, Lcom/google/zxing/client/result/h;-><init>(Ljava/lang/String;)V

    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    const/4 v0, 0x7

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    const/16 v2, 0x3f

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(I)I

    .line 46
    move-result v2

    .line 47
    if-ltz v2, :cond_3

    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    :cond_3
    :try_start_0
    invoke-static {v0}, Lcom/google/zxing/client/result/u;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_4

    .line 64
    sget-object v2, Lcom/google/zxing/client/result/i;->g:Ljava/util/regex/Pattern;

    .line 66
    invoke-virtual {v2, v0}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 69
    move-result-object v0

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    move-object v0, v1

    .line 72
    :goto_1
    invoke-static {p1}, Lcom/google/zxing/client/result/u;->m(Ljava/lang/String;)Ljava/util/Map;

    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_8

    .line 78
    if-nez v0, :cond_5

    .line 80
    const-string v2, "to"

    .line 82
    move-object v3, p1

    .line 83
    check-cast v3, Ljava/util/HashMap;

    .line 85
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Ljava/lang/String;

    .line 91
    if-eqz v2, :cond_5

    .line 93
    sget-object v0, Lcom/google/zxing/client/result/i;->g:Ljava/util/regex/Pattern;

    .line 95
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 98
    move-result-object v0

    .line 99
    :cond_5
    check-cast p1, Ljava/util/HashMap;

    .line 101
    const-string v2, "cc"

    .line 103
    invoke-virtual {p1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    move-result-object v2

    .line 107
    check-cast v2, Ljava/lang/String;

    .line 109
    if-eqz v2, :cond_6

    .line 111
    sget-object v3, Lcom/google/zxing/client/result/i;->g:Ljava/util/regex/Pattern;

    .line 113
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 116
    move-result-object v2

    .line 117
    goto :goto_2

    .line 118
    :cond_6
    move-object v2, v1

    .line 119
    :goto_2
    const-string v3, "bcc"

    .line 121
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    move-result-object v3

    .line 125
    check-cast v3, Ljava/lang/String;

    .line 127
    if-eqz v3, :cond_7

    .line 129
    sget-object v1, Lcom/google/zxing/client/result/i;->g:Ljava/util/regex/Pattern;

    .line 131
    invoke-virtual {v1, v3}, Ljava/util/regex/Pattern;->split(Ljava/lang/CharSequence;)[Ljava/lang/String;

    .line 134
    move-result-object v1

    .line 135
    :cond_7
    const-string v3, "subject"

    .line 137
    invoke-virtual {p1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Ljava/lang/String;

    .line 143
    const-string v4, "body"

    .line 145
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Ljava/lang/String;

    .line 151
    move-object v9, p1

    .line 152
    move-object v7, v1

    .line 153
    move-object v6, v2

    .line 154
    move-object v8, v3

    .line 155
    :goto_3
    move-object v5, v0

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    move-object v6, v1

    .line 158
    move-object v7, v6

    .line 159
    move-object v8, v7

    .line 160
    move-object v9, v8

    .line 161
    goto :goto_3

    .line 162
    :goto_4
    new-instance v4, Lcom/google/zxing/client/result/h;

    .line 164
    invoke-direct/range {v4 .. v9}, Lcom/google/zxing/client/result/h;-><init>([Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    return-object v4

    .line 168
    :catch_0
    return-object v1
.end method
