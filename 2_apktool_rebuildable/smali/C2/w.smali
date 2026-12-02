.class public final LC2/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final b:LI1/g;

.field public final c:LC2/u;

.field public final d:Ljava/lang/String;

.field public final e:I

.field public final f:LC2/l;

.field public final g:LC2/n;

.field public final h:LC2/x;

.field public final i:LC2/w;

.field public final j:LC2/w;

.field public final k:LC2/w;

.field public final l:J

.field public final m:J

.field public final n:LG2/e;


# direct methods
.method public constructor <init>(LI1/g;LC2/u;Ljava/lang/String;ILC2/l;LC2/n;LC2/x;LC2/w;LC2/w;LC2/w;JJLG2/e;)V
    .locals 5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    const-string v4, "request"

    invoke-static {v4, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "protocol"

    invoke-static {v4, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "message"

    invoke-static {v4, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LC2/w;->b:LI1/g;

    iput-object v2, v0, LC2/w;->c:LC2/u;

    iput-object v3, v0, LC2/w;->d:Ljava/lang/String;

    move v1, p4

    iput v1, v0, LC2/w;->e:I

    move-object v1, p5

    iput-object v1, v0, LC2/w;->f:LC2/l;

    move-object v1, p6

    iput-object v1, v0, LC2/w;->g:LC2/n;

    move-object v1, p7

    iput-object v1, v0, LC2/w;->h:LC2/x;

    move-object v1, p8

    iput-object v1, v0, LC2/w;->i:LC2/w;

    move-object v1, p9

    iput-object v1, v0, LC2/w;->j:LC2/w;

    move-object v1, p10

    iput-object v1, v0, LC2/w;->k:LC2/w;

    move-wide/from16 v1, p11

    iput-wide v1, v0, LC2/w;->l:J

    move-wide/from16 v1, p13

    iput-wide v1, v0, LC2/w;->m:J

    move-object/from16 v1, p15

    iput-object v1, v0, LC2/w;->n:LG2/e;

    return-void
.end method

.method public static a(LC2/w;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, LC2/w;->g:LC2/n;

    invoke-virtual {p0, p1}, LC2/n;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    :cond_0
    return-object p0
.end method


# virtual methods
.method public final b()Z
    .locals 3

    const/16 v0, 0xc8

    const/4 v1, 0x0

    iget v2, p0, LC2/w;->e:I

    if-gt v0, v2, :cond_0

    const/16 v0, 0x12c

    if-ge v2, v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, LC2/w;->h:LC2/x;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LC2/x;->close()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "response is not eligible for a body and must not be closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final f()LC2/v;
    .locals 3

    new-instance v0, LC2/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LC2/w;->b:LI1/g;

    iput-object v1, v0, LC2/v;->a:LI1/g;

    iget-object v1, p0, LC2/w;->c:LC2/u;

    iput-object v1, v0, LC2/v;->b:LC2/u;

    iget v1, p0, LC2/w;->e:I

    iput v1, v0, LC2/v;->c:I

    iget-object v1, p0, LC2/w;->d:Ljava/lang/String;

    iput-object v1, v0, LC2/v;->d:Ljava/lang/String;

    iget-object v1, p0, LC2/w;->f:LC2/l;

    iput-object v1, v0, LC2/v;->e:LC2/l;

    iget-object v1, p0, LC2/w;->g:LC2/n;

    invoke-virtual {v1}, LC2/n;->h()LC2/m;

    move-result-object v1

    iput-object v1, v0, LC2/v;->f:LC2/m;

    iget-object v1, p0, LC2/w;->h:LC2/x;

    iput-object v1, v0, LC2/v;->g:LC2/x;

    iget-object v1, p0, LC2/w;->i:LC2/w;

    iput-object v1, v0, LC2/v;->h:LC2/w;

    iget-object v1, p0, LC2/w;->j:LC2/w;

    iput-object v1, v0, LC2/v;->i:LC2/w;

    iget-object v1, p0, LC2/w;->k:LC2/w;

    iput-object v1, v0, LC2/v;->j:LC2/w;

    iget-wide v1, p0, LC2/w;->l:J

    iput-wide v1, v0, LC2/v;->k:J

    iget-wide v1, p0, LC2/w;->m:J

    iput-wide v1, v0, LC2/v;->l:J

    iget-object v1, p0, LC2/w;->n:LG2/e;

    iput-object v1, v0, LC2/v;->m:LG2/e;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Response{protocol="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LC2/w;->c:LC2/u;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", code="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LC2/w;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", message="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LC2/w;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LC2/w;->b:LI1/g;

    iget-object v1, v1, LI1/g;->c:Ljava/lang/Object;

    check-cast v1, LC2/p;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
