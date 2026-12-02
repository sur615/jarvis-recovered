.class public abstract Ld0/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ComponentCallbacks;
.implements Landroid/view/View$OnCreateContextMenuListener;
.implements Landroidx/lifecycle/v;
.implements Landroidx/lifecycle/i0;
.implements Landroidx/lifecycle/j;
.implements Lm0/f;


# static fields
.field public static final U:Ljava/lang/Object;


# instance fields
.field public A:Z

.field public B:Z

.field public final C:Z

.field public D:Z

.field public E:Landroid/view/ViewGroup;

.field public F:Landroid/view/View;

.field public G:Z

.field public H:Z

.field public I:Ld0/r;

.field public J:Z

.field public K:Z

.field public L:Ljava/lang/String;

.field public M:Landroidx/lifecycle/o;

.field public N:Landroidx/lifecycle/x;

.field public O:Ld0/Q;

.field public final P:Landroidx/lifecycle/E;

.field public Q:Lm0/e;

.field public final R:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final S:Ljava/util/ArrayList;

.field public final T:Ld0/o;

.field public b:I

.field public c:Landroid/os/Bundle;

.field public d:Landroid/util/SparseArray;

.field public e:Landroid/os/Bundle;

.field public f:Ljava/lang/String;

.field public g:Landroid/os/Bundle;

.field public h:Ld0/t;

.field public i:Ljava/lang/String;

.field public j:I

.field public k:Ljava/lang/Boolean;

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:I

.field public s:Ld0/I;

.field public t:Ld0/v;

.field public u:Ld0/I;

.field public v:Ld0/t;

.field public w:I

.field public x:I

.field public y:Ljava/lang/String;

.field public z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ld0/t;->U:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Ld0/t;->b:I

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ld0/t;->f:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Ld0/t;->i:Ljava/lang/String;

    iput-object v0, p0, Ld0/t;->k:Ljava/lang/Boolean;

    new-instance v0, Ld0/I;

    invoke-direct {v0}, Ld0/I;-><init>()V

    iput-object v0, p0, Ld0/t;->u:Ld0/I;

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->C:Z

    iput-boolean v0, p0, Ld0/t;->H:Z

    sget-object v0, Landroidx/lifecycle/o;->f:Landroidx/lifecycle/o;

    iput-object v0, p0, Ld0/t;->M:Landroidx/lifecycle/o;

    new-instance v0, Landroidx/lifecycle/E;

    invoke-direct {v0}, Landroidx/lifecycle/D;-><init>()V

    iput-object v0, p0, Ld0/t;->P:Landroidx/lifecycle/E;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object v0, p0, Ld0/t;->R:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Ld0/t;->S:Ljava/util/ArrayList;

    new-instance v0, Ld0/o;

    invoke-direct {v0, p0}, Ld0/o;-><init>(Ld0/t;)V

    iput-object v0, p0, Ld0/t;->T:Ld0/o;

    invoke-virtual {p0}, Ld0/t;->n()V

    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 0

    return-void
.end method

.method public B()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public C()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public D(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public E()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public F()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public G(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public H(Landroid/os/Bundle;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Ld0/t;->D:Z

    return-void
.end method

.method public I(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)V
    .locals 1

    iget-object p3, p0, Ld0/t;->u:Ld0/I;

    invoke-virtual {p3}, Ld0/I;->L()V

    const/4 p3, 0x1

    iput-boolean p3, p0, Ld0/t;->q:Z

    new-instance p3, Ld0/Q;

    invoke-virtual {p0}, Ld0/t;->d()Landroidx/lifecycle/h0;

    move-result-object v0

    invoke-direct {p3, p0, v0}, Ld0/Q;-><init>(Ld0/t;Landroidx/lifecycle/h0;)V

    iput-object p3, p0, Ld0/t;->O:Ld0/Q;

    invoke-virtual {p0, p1, p2}, Ld0/t;->w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Ld0/t;->F:Landroid/view/View;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ld0/t;->O:Ld0/Q;

    invoke-virtual {p1}, Ld0/Q;->f()V

    iget-object p1, p0, Ld0/t;->F:Landroid/view/View;

    iget-object p2, p0, Ld0/t;->O:Ld0/Q;

    invoke-static {p1, p2}, Landroidx/lifecycle/Y;->i(Landroid/view/View;Landroidx/lifecycle/v;)V

    iget-object p1, p0, Ld0/t;->F:Landroid/view/View;

    iget-object p2, p0, Ld0/t;->O:Ld0/Q;

    const-string p3, "<this>"

    invoke-static {p3, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const p3, 0x7f0902ea

    invoke-virtual {p1, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-object p1, p0, Ld0/t;->F:Landroid/view/View;

    iget-object p2, p0, Ld0/t;->O:Ld0/Q;

    invoke-static {p1, p2}, LS2/a;->O(Landroid/view/View;Lm0/f;)V

    iget-object p1, p0, Ld0/t;->P:Landroidx/lifecycle/E;

    iget-object p2, p0, Ld0/t;->O:Ld0/Q;

    invoke-virtual {p1, p2}, Landroidx/lifecycle/D;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ld0/t;->O:Ld0/Q;

    iget-object p1, p1, Ld0/Q;->d:Landroidx/lifecycle/x;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    iput-object p1, p0, Ld0/t;->O:Ld0/Q;

    :goto_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Called getViewLifecycleOwner() but onCreateView() returned null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final J()Lh/i;
    .locals 3

    invoke-virtual {p0}, Ld0/t;->g()Lh/i;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not attached to an activity."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final K()Landroid/content/Context;
    .locals 3

    invoke-virtual {p0}, Ld0/t;->i()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not attached to a context."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final L()Landroid/view/View;
    .locals 3

    iget-object v0, p0, Ld0/t;->F:Landroid/view/View;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " did not return a View from onCreateView() or this was called before onCreateView()."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final M(Landroid/os/Bundle;)V
    .locals 2

    if-eqz p1, :cond_0

    const-string v0, "android:support:fragments"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Ld0/t;->u:Ld0/I;

    invoke-virtual {v0, p1}, Ld0/I;->R(Landroid/os/Parcelable;)V

    iget-object p1, p0, Ld0/t;->u:Ld0/I;

    const/4 v0, 0x0

    iput-boolean v0, p1, Ld0/I;->E:Z

    iput-boolean v0, p1, Ld0/I;->F:Z

    iget-object v1, p1, Ld0/I;->L:Ld0/L;

    iput-boolean v0, v1, Ld0/L;->g:Z

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Ld0/I;->t(I)V

    :cond_0
    return-void
.end method

.method public final N(IIII)V
    .locals 1

    iget-object v0, p0, Ld0/t;->I:Ld0/r;

    if-nez v0, :cond_0

    if-nez p1, :cond_0

    if-nez p2, :cond_0

    if-nez p3, :cond_0

    if-nez p4, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Ld0/t;->f()Ld0/r;

    move-result-object v0

    iput p1, v0, Ld0/r;->b:I

    invoke-virtual {p0}, Ld0/t;->f()Ld0/r;

    move-result-object p1

    iput p2, p1, Ld0/r;->c:I

    invoke-virtual {p0}, Ld0/t;->f()Ld0/r;

    move-result-object p1

    iput p3, p1, Ld0/r;->d:I

    invoke-virtual {p0}, Ld0/t;->f()Ld0/r;

    move-result-object p1

    iput p4, p1, Ld0/r;->e:I

    return-void
.end method

.method public final O(Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Ld0/t;->s:Ld0/I;

    if-eqz v0, :cond_1

    iget-boolean v1, v0, Ld0/I;->E:Z

    if-nez v1, :cond_0

    iget-boolean v0, v0, Ld0/I;->F:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Fragment already added and state has been saved"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iput-object p1, p0, Ld0/t;->g:Landroid/os/Bundle;

    return-void
.end method

.method public final P(Landroid/content/Intent;)V
    .locals 2

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ld0/v;->h:Lh/i;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;Landroid/os/Bundle;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Fragment "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " not attached to Activity"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a()Lg0/c;
    .locals 4

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_1

    instance-of v1, v0, Landroid/app/Application;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Application;

    goto :goto_1

    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_2

    const/4 v1, 0x3

    const-string v2, "FragmentManager"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Could not find Application instance from Context "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    new-instance v1, Lg0/c;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lg0/c;-><init>(I)V

    iget-object v2, v1, Lg0/b;->a:Ljava/io/Serializable;

    check-cast v2, Ljava/util/LinkedHashMap;

    if-eqz v0, :cond_3

    sget-object v3, Landroidx/lifecycle/e0;->d:LU0/e;

    invoke-interface {v2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    sget-object v0, Landroidx/lifecycle/Y;->a:LU0/e;

    invoke-interface {v2, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Landroidx/lifecycle/Y;->b:LU0/e;

    invoke-interface {v2, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ld0/t;->g:Landroid/os/Bundle;

    if-eqz v0, :cond_4

    sget-object v3, Landroidx/lifecycle/Y;->c:LU0/e;

    invoke-interface {v2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object v1
.end method

.method public final b()Lm0/d;
    .locals 1

    iget-object v0, p0, Ld0/t;->Q:Lm0/e;

    iget-object v0, v0, Lm0/e;->b:Lm0/d;

    return-object v0
.end method

.method public c()La/a;
    .locals 1

    new-instance v0, Ld0/p;

    invoke-direct {v0, p0}, Ld0/p;-><init>(Ld0/t;)V

    return-object v0
.end method

.method public final d()Landroidx/lifecycle/h0;
    .locals 3

    iget-object v0, p0, Ld0/t;->s:Ld0/I;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ld0/t;->j()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    iget-object v0, p0, Ld0/t;->s:Ld0/I;

    iget-object v0, v0, Ld0/I;->L:Ld0/L;

    iget-object v0, v0, Ld0/L;->d:Ljava/util/HashMap;

    iget-object v1, p0, Ld0/t;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/h0;

    if-nez v1, :cond_0

    new-instance v1, Landroidx/lifecycle/h0;

    invoke-direct {v1}, Landroidx/lifecycle/h0;-><init>()V

    iget-object v2, p0, Ld0/t;->f:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-object v1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Can\'t access ViewModels from detached fragment"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final e()Landroidx/lifecycle/x;
    .locals 1

    iget-object v0, p0, Ld0/t;->N:Landroidx/lifecycle/x;

    return-object v0
.end method

.method public final f()Ld0/r;
    .locals 2

    iget-object v0, p0, Ld0/t;->I:Ld0/r;

    if-nez v0, :cond_0

    new-instance v0, Ld0/r;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v1, Ld0/t;->U:Ljava/lang/Object;

    iput-object v1, v0, Ld0/r;->g:Ljava/lang/Object;

    iput-object v1, v0, Ld0/r;->h:Ljava/lang/Object;

    iput-object v1, v0, Ld0/r;->i:Ljava/lang/Object;

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, v0, Ld0/r;->j:F

    const/4 v1, 0x0

    iput-object v1, v0, Ld0/r;->k:Landroid/view/View;

    iput-object v0, p0, Ld0/t;->I:Ld0/r;

    :cond_0
    iget-object v0, p0, Ld0/t;->I:Ld0/r;

    return-object v0
.end method

.method public final g()Lh/i;
    .locals 1

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Ld0/v;->g:Lh/i;

    :goto_0
    return-object v0
.end method

.method public final h()Ld0/I;
    .locals 3

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld0/t;->u:Ld0/I;

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " has not been attached yet."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final i()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Ld0/v;->h:Lh/i;

    :goto_0
    return-object v0
.end method

.method public final j()I
    .locals 2

    iget-object v0, p0, Ld0/t;->M:Landroidx/lifecycle/o;

    sget-object v1, Landroidx/lifecycle/o;->c:Landroidx/lifecycle/o;

    if-eq v0, v1, :cond_1

    iget-object v1, p0, Ld0/t;->v:Ld0/t;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p0, Ld0/t;->v:Ld0/t;

    invoke-virtual {v1}, Ld0/t;->j()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0

    :cond_1
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    return v0
.end method

.method public final k()Ld0/I;
    .locals 3

    iget-object v0, p0, Ld0/t;->s:Ld0/I;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not associated with a fragment manager."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final l()Landroid/content/res/Resources;
    .locals 1

    invoke-virtual {p0}, Ld0/t;->K()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    return-object v0
.end method

.method public final m()Ld0/Q;
    .locals 2

    iget-object v0, p0, Ld0/t;->O:Ld0/Q;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Can\'t access the Fragment View\'s LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final n()V
    .locals 3

    new-instance v0, Landroidx/lifecycle/x;

    invoke-direct {v0, p0}, Landroidx/lifecycle/x;-><init>(Landroidx/lifecycle/v;)V

    iput-object v0, p0, Ld0/t;->N:Landroidx/lifecycle/x;

    new-instance v0, Lm0/e;

    invoke-direct {v0, p0}, Lm0/e;-><init>(Lm0/f;)V

    iput-object v0, p0, Ld0/t;->Q:Lm0/e;

    iget-object v0, p0, Ld0/t;->S:Ljava/util/ArrayList;

    iget-object v1, p0, Ld0/t;->T:Ld0/o;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget v2, p0, Ld0/t;->b:I

    if-ltz v2, :cond_0

    invoke-virtual {v1}, Ld0/o;->a()V

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_0
    return-void
.end method

.method public final o()V
    .locals 3

    invoke-virtual {p0}, Ld0/t;->n()V

    iget-object v0, p0, Ld0/t;->f:Ljava/lang/String;

    iput-object v0, p0, Ld0/t;->L:Ljava/lang/String;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ld0/t;->f:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, Ld0/t;->l:Z

    iput-boolean v0, p0, Ld0/t;->m:Z

    iput-boolean v0, p0, Ld0/t;->n:Z

    iput-boolean v0, p0, Ld0/t;->o:Z

    iput-boolean v0, p0, Ld0/t;->p:Z

    iput v0, p0, Ld0/t;->r:I

    const/4 v1, 0x0

    iput-object v1, p0, Ld0/t;->s:Ld0/I;

    new-instance v2, Ld0/I;

    invoke-direct {v2}, Ld0/I;-><init>()V

    iput-object v2, p0, Ld0/t;->u:Ld0/I;

    iput-object v1, p0, Ld0/t;->t:Ld0/v;

    iput v0, p0, Ld0/t;->w:I

    iput v0, p0, Ld0/t;->x:I

    iput-object v1, p0, Ld0/t;->y:Ljava/lang/String;

    iput-boolean v0, p0, Ld0/t;->z:Z

    iput-boolean v0, p0, Ld0/t;->A:Z

    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Ld0/t;->D:Z

    return-void
.end method

.method public final onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V
    .locals 1

    invoke-virtual {p0}, Ld0/t;->J()Lh/i;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Landroid/app/Activity;->onCreateContextMenu(Landroid/view/ContextMenu;Landroid/view/View;Landroid/view/ContextMenu$ContextMenuInfo;)V

    return-void
.end method

.method public final onLowMemory()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public final p()Z
    .locals 1

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Ld0/t;->l:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final q()Z
    .locals 3

    iget-boolean v0, p0, Ld0/t;->z:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ld0/t;->s:Ld0/I;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v2, p0, Ld0/t;->v:Ld0/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v2, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ld0/t;->q()Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    return v1
.end method

.method public final r()Z
    .locals 1

    iget v0, p0, Ld0/t;->r:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public s()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public final t(IILandroid/content/Intent;)V
    .locals 3

    const-string v0, "FragmentManager"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Fragment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " received the following in onActivityResult(): requestCode: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " resultCode: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " data: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "} ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld0/t;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ld0/t;->w:I

    if-eqz v1, :cond_0

    const-string v1, " id=0x"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Ld0/t;->w:I

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    iget-object v1, p0, Ld0/t;->y:Ljava/lang/String;

    if-eqz v1, :cond_1

    const-string v1, " tag="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Ld0/t;->y:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Lh/i;)V
    .locals 1

    const/4 p1, 0x1

    iput-boolean p1, p0, Ld0/t;->D:Z

    iget-object v0, p0, Ld0/t;->t:Ld0/v;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, v0, Ld0/v;->g:Lh/i;

    :goto_0
    if-eqz v0, :cond_1

    iput-boolean p1, p0, Ld0/t;->D:Z

    :cond_1
    return-void
.end method

.method public v(Landroid/os/Bundle;)V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    invoke-virtual {p0, p1}, Ld0/t;->M(Landroid/os/Bundle;)V

    iget-object p1, p0, Ld0/t;->u:Ld0/I;

    iget v1, p1, Ld0/I;->s:I

    if-lt v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, p1, Ld0/I;->E:Z

    iput-boolean v1, p1, Ld0/I;->F:Z

    iget-object v2, p1, Ld0/I;->L:Ld0/L;

    iput-boolean v1, v2, Ld0/L;->g:Z

    invoke-virtual {p1, v0}, Ld0/I;->t(I)V

    :goto_0
    return-void
.end method

.method public w(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public x()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public y()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Ld0/t;->D:Z

    return-void
.end method

.method public z(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .locals 1

    iget-object p1, p0, Ld0/t;->t:Ld0/v;

    if-eqz p1, :cond_0

    iget-object p1, p1, Ld0/v;->k:Lh/i;

    invoke-virtual {p1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iget-object v0, p0, Ld0/t;->u:Ld0/I;

    iget-object v0, v0, Ld0/I;->f:Ld0/y;

    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->setFactory2(Landroid/view/LayoutInflater$Factory2;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
