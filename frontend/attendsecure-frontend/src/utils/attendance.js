// { id: { present, total, subjectName } } from a list of attendance records, grouped by one field.
function totalsBy(field, records) {
    const totals = {};
    for (const r of records ?? []) {
        const t = totals[r[field]] ?? (totals[r[field]] = { present: 0, total: 0, subjectName: r.subjectName });
        t.total += 1;
        if (r.status === "PRESENT") t.present += 1;
    }
    return totals;
}

export const bySubject = (records) => totalsBy("subjectId", records);
export const byStudent = (records) => totalsBy("studentId", records);

export const statusWord = (status) => (status === "PRESENT" ? "present" : "absent");
