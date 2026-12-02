.class public final LC2/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LI1/g;

.field public b:LC2/u;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:LC2/l;

.field public f:LC2/m;

.field public g:LC2/x;

.field public h:LC2/w;

.field public i:LC2/w;

.field public j:LC2/w;

.field public k:J

.field public l:J

.field public m:LG2/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, LC2/v;->c:I

    new-instance v0, LC2/m;

    invoke-direct {v0}, LC2/m;-><init>()V

    iput-object v0, p0, LC2/v;->f:LC2/m;

    return-void
.end method

.method public static b(LC2/w;Ljava/lang/String;)V
    .locals 1

    if-eqz p0, :cond_4

    iget-object v0, p0, LC2/w;->h:LC2/x;

    if-nez v0, :cond_3

    iget-object v0, p0, LC2/w;->i:LC2/w;

    if-nez v0, :cond_2

    iget-object v0, p0, LC2/w;->j:LC2/w;

    if-nez v0, :cond_1

    iget-object p0, p0, LC2/w;->k:LC2/w;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const-string p0, ".priorResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const-string p0, ".cacheResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    const-string p0, ".networkResponse != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    const-string p0, ".body != null"

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    :goto_0
    return-void
.end method


# virtual methods
.method public final a()LC2/w;
    .locals 18

    move-object/from16 v0, p0

    iget v5, v0, LC2/v;->c:I

    if-ltz v5, :cond_3

    iget-object v2, v0, LC2/v;->a:LI1/g;

    if-eqz v2, :cond_2

    iget-object v3, v0, LC2/v;->b:LC2/u;

    if-eqz v3, :cond_1

    iget-object v4, v0, LC2/v;->d:Ljava/lang/String;

    if-eqz v4, :cond_0

    iget-object v6, v0, LC2/v;->e:LC2/l;

    iget-object v1, v0, LC2/v;->f:LC2/m;

    invoke-virtual {v1}, LC2/m;->b()LC2/n;

    move-result-object v7

    iget-object v8, v0, LC2/v;->g:LC2/x;

    iget-object v9, v0, LC2/v;->h:LC2/w;

    iget-object v10, v0, LC2/v;->i:LC2/w;

    iget-object v11, v0, LC2/v;->j:LC2/w;

    iget-wide v12, v0, LC2/v;->k:J

    iget-wide v14, v0, LC2/v;->l:J

    iget-object v1, v0, LC2/v;->m:LG2/e;

    new-instance v17, LC2/w;

    move-object/from16 v16, v1

    move-object/from16 v1, v17

    invoke-direct/range {v1 .. v16}, LC2/w;-><init>(LI1/g;LC2/u;Ljava/lang/String;ILC2/l;LC2/n;LC2/x;LC2/w;LC2/w;LC2/w;JJLG2/e;)V

    return-object v17

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "message == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "protocol == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "request == null"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "code < 0: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v0, LC2/v;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
.end method
