.class public final Ld0/q;
.super Ld0/s;
.source "SourceFile"


# instance fields
.field public final synthetic a:LB/a;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic c:Ld0/E;

.field public final synthetic d:LQ1/b;

.field public final synthetic e:LQ1/v;


# direct methods
.method public constructor <init>(LQ1/v;LB/a;Ljava/util/concurrent/atomic/AtomicReference;Ld0/E;LQ1/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld0/q;->e:LQ1/v;

    iput-object p2, p0, Ld0/q;->a:LB/a;

    iput-object p3, p0, Ld0/q;->b:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p4, p0, Ld0/q;->c:Ld0/E;

    iput-object p5, p0, Ld0/q;->d:LQ1/b;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fragment_"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Ld0/q;->e:LQ1/v;

    iget-object v2, v1, Ld0/t;->f:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "_rq#"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, Ld0/t;->R:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Ld0/q;->a:LB/a;

    iget-object v2, v2, LB/a;->c:Ljava/lang/Object;

    check-cast v2, LQ1/v;

    iget-object v3, v2, Ld0/t;->t:Ld0/v;

    if-eqz v3, :cond_0

    iget-object v2, v3, Ld0/v;->k:Lh/i;

    iget-object v2, v2, Lb/o;->j:Lb/m;

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ld0/t;->J()Lh/i;

    move-result-object v2

    iget-object v2, v2, Lb/o;->j:Lb/m;

    :goto_0
    iget-object v3, p0, Ld0/q;->c:Ld0/E;

    iget-object v4, p0, Ld0/q;->d:LQ1/b;

    invoke-virtual {v2, v0, v1, v3, v4}, Lb/m;->d(Ljava/lang/String;Landroidx/lifecycle/v;LK2/d;Ld/b;)Ld/h;

    move-result-object v0

    iget-object v1, p0, Ld0/q;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void
.end method
