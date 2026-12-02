.class public abstract Landroidx/lifecycle/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LU0/e;

.field public static final b:LU0/e;

.field public static final c:LU0/e;

.field public static final d:Lh0/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/Y;->a:LU0/e;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/Y;->b:LU0/e;

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/Y;->c:LU0/e;

    new-instance v0, Lh0/c;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/lifecycle/Y;->d:Lh0/c;

    return-void
.end method

.method public static final a(Landroidx/lifecycle/d0;Lm0/d;Landroidx/lifecycle/x;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "lifecycle"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "androidx.lifecycle.savedstate.vm.tag"

    invoke-virtual {p0, v0}, Landroidx/lifecycle/d0;->c(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/W;

    if-eqz p0, :cond_2

    iget-boolean v0, p0, Landroidx/lifecycle/W;->d:Z

    if-nez v0, :cond_2

    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/W;->b(Lm0/d;Landroidx/lifecycle/x;)V

    iget-object p0, p2, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v0, Landroidx/lifecycle/o;->c:Landroidx/lifecycle/o;

    if-eq p0, v0, :cond_1

    sget-object v0, Landroidx/lifecycle/o;->e:Landroidx/lifecycle/o;

    invoke-virtual {p0, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p0

    if-ltz p0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Landroidx/lifecycle/g;

    const/4 v0, 0x1

    invoke-direct {p0, p2, v0, p1}, Landroidx/lifecycle/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-virtual {p2, p0}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lm0/d;->g()V

    :cond_2
    :goto_1
    return-void
.end method

.method public static b(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/V;
    .locals 5

    if-nez p0, :cond_2

    if-nez p1, :cond_0

    new-instance p0, Landroidx/lifecycle/V;

    invoke-direct {p0}, Landroidx/lifecycle/V;-><init>()V

    goto :goto_1

    :cond_0
    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string v2, "key"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    new-instance p1, Landroidx/lifecycle/V;

    invoke-direct {p1, p0}, Landroidx/lifecycle/V;-><init>(Ljava/util/HashMap;)V

    move-object p0, p1

    :goto_1
    return-object p0

    :cond_2
    const-class p1, Landroidx/lifecycle/V;

    invoke-virtual {p1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    const-string p1, "keys"

    invoke-virtual {p0, p1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    const-string v0, "values"

    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p0

    if-eqz p1, :cond_4

    if-eqz p0, :cond_4

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ne v0, v1, :cond_4

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v1, :cond_3

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v4, v3}, Lkotlin/jvm/internal/i;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v0, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    new-instance p0, Landroidx/lifecycle/V;

    invoke-direct {p0, v0}, Landroidx/lifecycle/V;-><init>(Ljava/util/HashMap;)V

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Invalid bundle passed as restored state"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final c(Lg0/c;)Landroidx/lifecycle/V;
    .locals 7

    sget-object v0, Landroidx/lifecycle/Y;->a:LU0/e;

    iget-object p0, p0, Lg0/b;->a:Ljava/io/Serializable;

    check-cast p0, Ljava/util/LinkedHashMap;

    invoke-virtual {p0, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lm0/f;

    if-eqz v0, :cond_8

    sget-object v1, Landroidx/lifecycle/Y;->b:LU0/e;

    invoke-virtual {p0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/i0;

    if-eqz v1, :cond_7

    sget-object v2, Landroidx/lifecycle/Y;->c:LU0/e;

    invoke-virtual {p0, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/os/Bundle;

    sget-object v3, Lh0/c;->a:Lh0/c;

    invoke-virtual {p0, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-eqz p0, :cond_6

    invoke-interface {v0}, Lm0/f;->b()Lm0/d;

    move-result-object v0

    invoke-virtual {v0}, Lm0/d;->d()Lm0/c;

    move-result-object v0

    instance-of v3, v0, Landroidx/lifecycle/Z;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v0, Landroidx/lifecycle/Z;

    goto :goto_0

    :cond_0
    move-object v0, v4

    :goto_0
    if-eqz v0, :cond_5

    invoke-static {v1}, Landroidx/lifecycle/Y;->f(Landroidx/lifecycle/i0;)Landroidx/lifecycle/a0;

    move-result-object v1

    iget-object v1, v1, Landroidx/lifecycle/a0;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/lifecycle/V;

    if-nez v3, :cond_4

    sget-object v3, Landroidx/lifecycle/V;->f:[Ljava/lang/Class;

    invoke-virtual {v0}, Landroidx/lifecycle/Z;->b()V

    iget-object v3, v0, Landroidx/lifecycle/Z;->c:Landroid/os/Bundle;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    goto :goto_1

    :cond_1
    move-object v3, v4

    :goto_1
    iget-object v5, v0, Landroidx/lifecycle/Z;->c:Landroid/os/Bundle;

    if-eqz v5, :cond_2

    invoke-virtual {v5, p0}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    :cond_2
    iget-object v5, v0, Landroidx/lifecycle/Z;->c:Landroid/os/Bundle;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Landroid/os/BaseBundle;->isEmpty()Z

    move-result v5

    const/4 v6, 0x1

    if-ne v5, v6, :cond_3

    iput-object v4, v0, Landroidx/lifecycle/Z;->c:Landroid/os/Bundle;

    :cond_3
    invoke-static {v3, v2}, Landroidx/lifecycle/Y;->b(Landroid/os/Bundle;Landroid/os/Bundle;)Landroidx/lifecycle/V;

    move-result-object v3

    invoke-interface {v1, p0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object v3

    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "enableSavedStateHandles() wasn\'t called prior to createSavedStateHandle() call"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(Lm0/f;)V
    .locals 3

    invoke-interface {p0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object v0

    iget-object v0, v0, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v1, Landroidx/lifecycle/o;->c:Landroidx/lifecycle/o;

    if-eq v0, v1, :cond_1

    sget-object v1, Landroidx/lifecycle/o;->d:Landroidx/lifecycle/o;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Failed requirement."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    invoke-interface {p0}, Lm0/f;->b()Lm0/d;

    move-result-object v0

    invoke-virtual {v0}, Lm0/d;->d()Lm0/c;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Landroidx/lifecycle/Z;

    invoke-interface {p0}, Lm0/f;->b()Lm0/d;

    move-result-object v1

    move-object v2, p0

    check-cast v2, Landroidx/lifecycle/i0;

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/Z;-><init>(Lm0/d;Landroidx/lifecycle/i0;)V

    invoke-interface {p0}, Lm0/f;->b()Lm0/d;

    move-result-object v1

    const-string v2, "androidx.lifecycle.internal.SavedStateHandlesProvider"

    invoke-virtual {v1, v2, v0}, Lm0/d;->f(Ljava/lang/String;Lm0/c;)V

    invoke-interface {p0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p0

    new-instance v1, Landroidx/lifecycle/e;

    const/4 v2, 0x1

    invoke-direct {v1, v2, v0}, Landroidx/lifecycle/e;-><init>(ILjava/lang/Object;)V

    invoke-virtual {p0, v1}, Landroidx/lifecycle/x;->a(Landroidx/lifecycle/u;)V

    :cond_2
    return-void
.end method

.method public static final e(Landroidx/lifecycle/v;)Landroidx/lifecycle/q;
    .locals 4

    const-string v0, "<this>"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p0

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, Landroidx/lifecycle/x;->a:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/q;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    new-instance v1, Landroidx/lifecycle/q;

    invoke-static {}, Lt2/v;->b()Lt2/n0;

    move-result-object v2

    sget-object v3, Lt2/C;->a:LA2/e;

    sget-object v3, Ly2/o;->a:Lu2/d;

    iget-object v3, v3, Lu2/d;->g:Lu2/d;

    invoke-static {v2, v3}, LS2/a;->M(Lb2/g;Lb2/i;)Lb2/i;

    move-result-object v2

    invoke-direct {v1, p0, v2}, Landroidx/lifecycle/q;-><init>(Landroidx/lifecycle/x;Lb2/i;)V

    :cond_1
    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    sget-object p0, Lt2/C;->a:LA2/e;

    sget-object p0, Ly2/o;->a:Lu2/d;

    iget-object p0, p0, Lu2/d;->g:Lu2/d;

    new-instance v0, Landroidx/lifecycle/p;

    invoke-direct {v0, v1, v2}, Landroidx/lifecycle/p;-><init>(Landroidx/lifecycle/q;Lb2/d;)V

    const/4 v3, 0x2

    invoke-static {v1, p0, v2, v0, v3}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    :goto_1
    return-object v1

    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_1

    goto :goto_0
.end method

.method public static final f(Landroidx/lifecycle/i0;)Landroidx/lifecycle/a0;
    .locals 3

    new-instance v0, Landroidx/lifecycle/X;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p0}, Landroidx/lifecycle/i0;->d()Landroidx/lifecycle/h0;

    move-result-object v1

    instance-of v2, p0, Landroidx/lifecycle/j;

    if-eqz v2, :cond_0

    check-cast p0, Landroidx/lifecycle/j;

    invoke-interface {p0}, Landroidx/lifecycle/j;->a()Lg0/c;

    move-result-object p0

    goto :goto_0

    :cond_0
    sget-object p0, Lg0/a;->b:Lg0/a;

    :goto_0
    const-string v2, "store"

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v2, "defaultCreationExtras"

    invoke-static {v2, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, LG1/h;

    invoke-direct {v2, v1, v0, p0}, LG1/h;-><init>(Landroidx/lifecycle/h0;Landroidx/lifecycle/f0;Lg0/b;)V

    const-class p0, Landroidx/lifecycle/a0;

    invoke-static {p0}, Lkotlin/jvm/internal/u;->a(Ljava/lang/Class;)Lkotlin/jvm/internal/d;

    move-result-object p0

    const-string v0, "androidx.lifecycle.internal.SavedStateHandlesVM"

    invoke-virtual {v2, p0, v0}, LG1/h;->q(Lkotlin/jvm/internal/d;Ljava/lang/String;)Landroidx/lifecycle/d0;

    move-result-object p0

    check-cast p0, Landroidx/lifecycle/a0;

    return-object p0
.end method

.method public static final g(LQ1/V;)Lh0/a;
    .locals 4

    sget-object v0, Landroidx/lifecycle/Y;->d:Lh0/c;

    monitor-enter v0

    :try_start_0
    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1}, Landroidx/lifecycle/d0;->c(Ljava/lang/String;)Ljava/lang/AutoCloseable;

    move-result-object v1

    check-cast v1, Lh0/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v1, :cond_0

    :try_start_1
    sget-object v1, Lt2/C;->a:LA2/e;

    sget-object v1, Ly2/o;->a:Lu2/d;

    iget-object v1, v1, Lu2/d;->g:Lu2/d;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_2
    sget-object v1, Lb2/j;->b:Lb2/j;

    :goto_0
    new-instance v2, Lh0/a;

    invoke-static {}, Lt2/v;->b()Lt2/n0;

    move-result-object v3

    invoke-interface {v1, v3}, Lb2/i;->plus(Lb2/i;)Lb2/i;

    move-result-object v1

    invoke-direct {v2, v1}, Lh0/a;-><init>(Lb2/i;)V

    const-string v1, "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"

    invoke-virtual {p0, v1, v2}, Landroidx/lifecycle/d0;->a(Ljava/lang/String;Ljava/lang/AutoCloseable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v1, v2

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_0
    :goto_1
    monitor-exit v0

    return-object v1

    :goto_2
    monitor-exit v0

    throw p0
.end method

.method public static final h(Landroidx/lifecycle/v;Lk2/p;Ld2/h;)Ljava/lang/Object;
    .locals 3

    invoke-interface {p0}, Landroidx/lifecycle/v;->e()Landroidx/lifecycle/x;

    move-result-object p0

    iget-object v0, p0, Landroidx/lifecycle/x;->d:Landroidx/lifecycle/o;

    sget-object v1, Landroidx/lifecycle/o;->b:Landroidx/lifecycle/o;

    sget-object v2, LX1/j;->a:LX1/j;

    if-ne v0, v1, :cond_1

    :cond_0
    move-object p0, v2

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/lifecycle/P;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Landroidx/lifecycle/P;-><init>(Landroidx/lifecycle/x;Lk2/p;Lb2/d;)V

    invoke-static {v0, p2}, Lt2/v;->f(Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, Lc2/a;->b:Lc2/a;

    if-ne p0, p1, :cond_0

    :goto_0
    sget-object p1, Lc2/a;->b:Lc2/a;

    if-ne p0, p1, :cond_2

    return-object p0

    :cond_2
    return-object v2
.end method

.method public static final i(Landroid/view/View;Landroidx/lifecycle/v;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x7f0902e7

    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-void
.end method
