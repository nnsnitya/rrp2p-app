import { myAxios } from "./helper"

export const loadDashboard = () => {
    return myAxios.get(`/po/dashboard`).then(resp => resp);
}