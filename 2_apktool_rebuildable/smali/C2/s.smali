.class public final LC2/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:LB/a;

.field public a:LB/j;

.field public b:LB/a;

.field public final c:Ljava/util/ArrayList;

.field public final d:Ljava/util/ArrayList;

.field public e:LD2/a;

.field public f:Z

.field public g:LC2/b;

.field public h:Z

.field public i:Z

.field public j:LC2/b;

.field public k:LC2/b;

.field public l:Ljava/net/ProxySelector;

.field public m:LC2/b;

.field public n:Ljavax/net/SocketFactory;

.field public o:Ljavax/net/ssl/SSLSocketFactory;

.field public p:Ljavax/net/ssl/X509TrustManager;

.field public q:Ljava/util/List;

.field public r:Ljava/util/List;

.field public s:LO2/c;

.field public t:LC2/e;

.field public u:LS2/a;

.field public v:I

.field public w:I

.field public x:I

.field public y:I

.field public z:J


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LB/j;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LB/j;-><init>(I)V

    iput-object v0, p0, LC2/s;->a:LB/j;

    new-instance v0, LB/a;

    invoke-direct {v0, v1}, LB/a;-><init>(I)V

    iput-object v0, p0, LC2/s;->b:LB/a;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LC2/s;->c:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LC2/s;->d:Ljava/util/ArrayList;

    new-instance v0, LD2/a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LD2/a;-><init>(I)V

    iput-object v0, p0, LC2/s;->e:LD2/a;

    const/4 v0, 0x1

    iput-boolean v0, p0, LC2/s;->f:Z

    sget-object v1, LC2/b;->a:LC2/b;

    iput-object v1, p0, LC2/s;->g:LC2/b;

    iput-boolean v0, p0, LC2/s;->h:Z

    iput-boolean v0, p0, LC2/s;->i:Z

    sget-object v0, LC2/b;->b:LC2/b;

    iput-object v0, p0, LC2/s;->j:LC2/b;

    sget-object v0, LC2/b;->c:LC2/b;

    iput-object v0, p0, LC2/s;->k:LC2/b;

    iput-object v1, p0, LC2/s;->m:LC2/b;

    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    const-string v1, "getDefault()"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, p0, LC2/s;->n:Ljavax/net/SocketFactory;

    sget-object v0, LC2/t;->D:Ljava/util/List;

    iput-object v0, p0, LC2/s;->q:Ljava/util/List;

    sget-object v0, LC2/t;->C:Ljava/util/List;

    iput-object v0, p0, LC2/s;->r:Ljava/util/List;

    sget-object v0, LO2/c;->a:LO2/c;

    iput-object v0, p0, LC2/s;->s:LO2/c;

    sget-object v0, LC2/e;->c:LC2/e;

    iput-object v0, p0, LC2/s;->t:LC2/e;

    const/16 v0, 0x2710

    iput v0, p0, LC2/s;->v:I

    iput v0, p0, LC2/s;->w:I

    iput v0, p0, LC2/s;->x:I

    const-wide/16 v0, 0x400

    iput-wide v0, p0, LC2/s;->z:J

    return-void
.end method


# virtual methods
.method public final a(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    const-string v0, "unit"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "timeout"

    invoke-static {v0, p1, p2, p3}, LD2/c;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, LC2/s;->v:I

    return-void
.end method

.method public final b(JLjava/util/concurrent/TimeUnit;)V
    .locals 1

    const-string v0, "unit"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "timeout"

    invoke-static {v0, p1, p2, p3}, LD2/c;->b(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, LC2/s;->w:I

    return-void
.end method
