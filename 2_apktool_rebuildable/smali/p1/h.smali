.class public final Lp1/h;
.super Lp1/f;
.source "SourceFile"


# static fields
.field public static final b:Lp1/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lp1/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp1/h;->b:Lp1/h;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Lp1/h;

    return p1
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, Lp1/h;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
