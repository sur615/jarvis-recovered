.class public Li0/a;
.super Landroidx/lifecycle/d0;
.source "SourceFile"


# static fields
.field public static final c:Ld0/K;


# instance fields
.field public final b:Ls/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld0/K;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ld0/K;-><init>(I)V

    sput-object v0, Li0/a;->c:Ld0/K;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/lifecycle/d0;-><init>()V

    new-instance v0, Ls/l;

    invoke-direct {v0}, Ls/l;-><init>()V

    iput-object v0, p0, Li0/a;->b:Ls/l;

    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    iget-object v0, p0, Li0/a;->b:Ls/l;

    iget v1, v0, Ls/l;->d:I

    const/4 v2, 0x0

    if-gtz v1, :cond_1

    iget-object v3, v0, Ls/l;->c:[Ljava/lang/Object;

    move v4, v2

    :goto_0
    if-ge v4, v1, :cond_0

    const/4 v5, 0x0

    aput-object v5, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    iput v2, v0, Ls/l;->d:I

    return-void

    :cond_1
    iget-object v0, v0, Ls/l;->c:[Ljava/lang/Object;

    aget-object v0, v0, v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method
