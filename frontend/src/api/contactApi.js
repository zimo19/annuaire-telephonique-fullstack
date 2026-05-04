import htttp from "./http";

export async function getContacts(){
    const {data} = await http.get('/contacts');
    return data;
}