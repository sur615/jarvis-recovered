.class public final Ly2/B;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lb2/i;

.field public final b:[Ljava/lang/Object;

.field public final c:[Ly2/y;

.field public d:I


# direct methods
.method public constructor <init>(ILb2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ly2/B;->a:Lb2/i;

    new-array p2, p1, [Ljava/lang/Object;

    iput-object p2, p0, Ly2/B;->b:[Ljava/lang/Object;

    new-array p1, p1, [Ly2/y;

    iput-object p1, p0, Ly2/B;->c:[Ly2/y;

    return-void
.end method
