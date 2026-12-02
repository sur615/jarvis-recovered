.class public abstract Ll0/M;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll0/N;

.field public b:Z

.field public final c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ll0/N;

    invoke-direct {v0}, Landroid/database/Observable;-><init>()V

    iput-object v0, p0, Ll0/M;->a:Ll0/N;

    const/4 v0, 0x0

    iput-boolean v0, p0, Ll0/M;->b:Z

    const/4 v0, 0x1

    iput v0, p0, Ll0/M;->c:I

    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public b(I)J
    .locals 2

    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public abstract c(Ll0/l0;I)V
.end method

.method public abstract d(Landroid/view/ViewGroup;)Ll0/l0;
.end method
