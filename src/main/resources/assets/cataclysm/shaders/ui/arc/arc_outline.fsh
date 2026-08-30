#version 150

in vec2 FragCoord;
flat in int QuadIndex;

layout(std140) uniform ArcOutlineParamsArray {
    vec4 params[1024];
};

out vec4 OutColor;

void main() {
    int base = QuadIndex * 4;
    vec4 arc = params[base];
    vec4 outline = params[base + 1];
    vec4 fillColor = params[base + 2];
    vec4 outlineColor = params[base + 3];

    vec2 coord = clamp(FragCoord, vec2(0.0), vec2(1.0));
    vec2 size = vec2(max(arc.x, 1.0));
    vec2 p = (coord - vec2(0.5)) * size;

    float rotation = radians(arc.w);
    float c = cos(rotation);
    float s = sin(rotation);
    vec2 q = vec2(
        p.x * c + p.y * s,
        -p.x * s + p.y * c
    );
    float halfArc = radians(arc.z) * 0.5;
    float outerRadius = arc.x * 0.5;
    float thickness = arc.y;
    float halfThickness = thickness * 0.5;
    float midRadius = outerRadius - halfThickness;
    float outlineThickness = outline.x;

    float dist;
    float fillDist;
    if (halfArc >= 3.14159265 - 1e-4) {
        dist = abs(length(q) - midRadius) - halfThickness;
        float fillHalfThickness = max(halfThickness - outlineThickness, 0.0);
        fillDist = abs(length(q) - midRadius) - fillHalfThickness;
    } else {
        float ang = abs(atan(q.y, q.x));
        float fillHalfThickness = max(halfThickness - outlineThickness, 0.0);
        if (ang <= halfArc) {
            dist = abs(length(q) - midRadius) - halfThickness;
            fillDist = abs(length(q) - midRadius) - fillHalfThickness;
        } else {
            vec2 capPt = vec2(cos(halfArc), sin(halfArc)) * midRadius;
            dist = length(vec2(q.x, abs(q.y)) - capPt) - halfThickness;
            fillDist = length(vec2(q.x, abs(q.y)) - capPt) - fillHalfThickness;
        }
    }
    float edge = max(fwidth(length(q)), 0.75);
    float arcAlpha = 1.0 - smoothstep(-edge, edge, dist);

    if (arcAlpha <= 0.0) {
        discard;
    }

    float fillAlpha = 1.0 - smoothstep(-edge, edge, fillDist);

    vec4 fill = fillColor * fillAlpha;
    vec4 outlineResult = outlineColor * (1.0 - fillAlpha);
    vec4 finalColor = fill + outlineResult;

    OutColor = vec4(finalColor.rgb, finalColor.a * arcAlpha);
}
